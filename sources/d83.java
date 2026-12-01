// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class d83 extends alb implements tt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d83(Object obj, dy2 dy2Var, byte b) {
        super(1, dy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ag0
    public final dy2 create(dy2 dy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new d83((noa) obj, dy2Var, (byte) 0);
            default:
                return new d83((q93) obj, dy2Var, (byte) 1);
        }
    }

    @Override // tt4
    public final Object invoke(Object obj) {
        byte b = this.a;
        jec jecVar = jec.a;
        dy2 dy2Var = (dy2) obj;
        switch (b) {
        }
        return ((d83) create(dy2Var)).invokeSuspend(jecVar);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                jec jecVar = jec.a;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                        return jecVar;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                noa noaVar = (noa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) noaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = noaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    et3.d("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) noaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = noaVar.c;
                    String str = noaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        loa.a(context, str);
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
                if (jecVar == zy2Var) {
                    return zy2Var;
                }
                return jecVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    l3f.b(obj);
                    this.b = true;
                    Object invoke = ((q93) obj2).invoke(this);
                    return invoke == zy2Var ? zy2Var : invoke;
                }
                if (z2) {
                    l3f.b(obj);
                    return obj;
                }
                qmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
