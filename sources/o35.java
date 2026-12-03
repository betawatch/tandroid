// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class o35 extends gh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o35(int i, ag4 ag4Var, v35 v35Var, w35 w35Var, Context context, Looper looper) {
        super(context, looper, r5, i, new gw8((Object) v35Var, (byte) 25), new v59(w35Var, (byte) 22), (String) ag4Var.e);
        rkf rkfVar;
        synchronized (rkf.g) {
            rkf rkfVar2 = rkf.h;
            if (rkfVar2 == null) {
                rkfVar2 = new rkf(context.getApplicationContext(), context.getMainLooper());
                rkf.h = rkfVar2;
            }
            rkfVar = rkfVar2;
        }
        Object obj = t35.d;
        u2f.h(v35Var);
        u2f.h(w35Var);
        Set set = (Set) ag4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                knb.g("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
