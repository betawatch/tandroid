// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f83 extends yib implements ws4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f83(Object obj, fy2 fy2Var, byte b) {
        super(1, fy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // qg0
    public final fy2 create(fy2 fy2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new f83((ima) obj, fy2Var, (byte) 0);
            default:
                return new f83((s93) obj, fy2Var, (byte) 1);
        }
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        fy2 fy2Var = (fy2) obj;
        switch (b) {
        }
        return ((f83) create(fy2Var)).invokeSuspend(iccVar);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                icc iccVar = icc.a;
                if (z) {
                    if (z) {
                        w0f.b(obj);
                        return iccVar;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                ima imaVar = (ima) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) imaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = imaVar.f;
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
                if (((SharedPreferences) imaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = imaVar.c;
                    String str = imaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        gma.a(context, str);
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
                if (iccVar == bz2Var) {
                    return bz2Var;
                }
                return iccVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    w0f.b(obj);
                    this.b = true;
                    Object invoke = ((s93) obj2).invoke(this);
                    return invoke == bz2Var ? bz2Var : invoke;
                }
                if (z2) {
                    w0f.b(obj);
                    return obj;
                }
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
