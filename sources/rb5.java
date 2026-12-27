// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class rb5 extends aj0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rb5(int i, sl4 sl4Var, xb5 xb5Var, yb5 yb5Var, Context context, Looper looper) {
        super(context, looper, r5, i, new h8a((Object) xb5Var, (byte) 18), new hde((Object) yb5Var, (byte) 4), (String) sl4Var.e);
        njh njhVar;
        synchronized (njh.g) {
            njh njhVar2 = njh.h;
            if (njhVar2 == null) {
                njhVar2 = new njh(context.getApplicationContext(), context.getMainLooper());
                njh.h = njhVar2;
            }
            njhVar = njhVar2;
        }
        Object obj = vb5.d;
        t2h.h(xb5Var);
        t2h.h(yb5Var);
        Set set = (Set) sl4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                ujd.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
