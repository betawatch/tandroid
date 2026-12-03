// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class m35 extends fh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m35(int i, yf4 yf4Var, t35 t35Var, u35 u35Var, Context context, Looper looper) {
        super(context, looper, r5, i, new fw8((Object) t35Var, (byte) 25), new u59(u35Var, (byte) 22), (String) yf4Var.e);
        rkf rkfVar;
        synchronized (rkf.g) {
            rkf rkfVar2 = rkf.h;
            if (rkfVar2 == null) {
                rkfVar2 = new rkf(context.getApplicationContext(), context.getMainLooper());
                rkf.h = rkfVar2;
            }
            rkfVar = rkfVar2;
        }
        Object obj = r35.d;
        u2f.h(t35Var);
        u2f.h(u35Var);
        Set set = (Set) yf4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                jnb.g("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
