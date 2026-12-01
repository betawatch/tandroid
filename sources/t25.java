// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class t25 extends sg0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t25(int i, ef4 ef4Var, a35 a35Var, b35 b35Var, Context context, Looper looper) {
        super(context, looper, r5, i, new ac9((Object) a35Var, (byte) 23), new qu8(b35Var, (byte) 25), (String) ef4Var.e);
        rjf rjfVar;
        synchronized (rjf.g) {
            rjf rjfVar2 = rjf.h;
            if (rjfVar2 == null) {
                rjfVar2 = new rjf(context.getApplicationContext(), context.getMainLooper());
                rjf.h = rjfVar2;
            }
            rjfVar = rjfVar2;
        }
        Object obj = y25.d;
        w1f.h(a35Var);
        w1f.h(b35Var);
        Set set = (Set) ef4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                qmb.g("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
