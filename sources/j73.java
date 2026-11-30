// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class j73 extends vjb implements ws4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j73(Object obj, kx2 kx2Var, byte b) {
        super(1, kx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // qf0
    public final kx2 create(kx2 kx2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new j73((hna) obj, kx2Var, (byte) 0);
            default:
                return new j73((w83) obj, kx2Var, (byte) 1);
        }
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        kx2 kx2Var = (kx2) obj;
        switch (b) {
        }
        return ((j73) create(kx2Var)).invokeSuspend(edcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                edc edcVar = edc.a;
                if (z) {
                    if (z) {
                        e2f.b(obj);
                        return edcVar;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                hna hnaVar = (hna) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) hnaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = hnaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    js3.e("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) hnaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = hnaVar.c;
                    String str = hnaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        fna.a(context, str);
                    } else {
                        File file = new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str.concat(".xml"));
                        File file2 = new File(file.getPath() + ".bak");
                        file.delete();
                        file2.delete();
                    }
                }
                if (linkedHashSet != null) {
                    linkedHashSet.clear();
                }
                if (edcVar == gy2Var) {
                    return gy2Var;
                }
                return edcVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    e2f.b(obj);
                    this.b = true;
                    Object invoke = ((w83) obj2).invoke(this);
                    return invoke == gy2Var ? gy2Var : invoke;
                }
                if (z2) {
                    e2f.b(obj);
                    return obj;
                }
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
