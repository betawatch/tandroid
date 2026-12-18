// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class oa5 extends di0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oa5(int i, wk4 wk4Var, wa5 wa5Var, xa5 xa5Var, Context context, Looper looper) {
        super(context, looper, r5, i, new grd((Object) wa5Var, (byte) 1), new zzb((Object) xa5Var, (byte) 8), (String) wk4Var.e);
        kzf kzfVar;
        synchronized (kzf.g) {
            kzf kzfVar2 = kzf.h;
            if (kzfVar2 == null) {
                kzfVar2 = new kzf(context.getApplicationContext(), context.getMainLooper());
                kzf.h = kzfVar2;
            }
            kzfVar = kzfVar2;
        }
        Object obj = ua5.d;
        mif.h(wa5Var);
        mif.h(xa5Var);
        Set set = (Set) wk4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                wzb.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
