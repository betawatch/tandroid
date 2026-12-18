// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c84 implements Runnable {
    public String a;
    public int b;
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList(0);
    public final ArrayList s = new ArrayList(0);
    public final LongSparseArray w = new LongSparseArray(0);
    public final /* synthetic */ d84 x;

    public c84(d84 d84Var) {
        this.x = d84Var;
    }

    public final boolean a() {
        return this.x.U.K0.J;
    }

    public final void b(Runnable runnable, boolean z) {
        String[] G0 = cm.G0();
        l47.d0(this.x.U.g1).c2(false, G0.length == 0 ? "" : G0[0], this.a, new w72((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        d84 d84Var = this.x;
        i84 i84Var = d84Var.U;
        if (TextUtils.isEmpty(d84Var.R)) {
            gn9 adapter = i84Var.H0.getAdapter();
            a84 a84Var = i84Var.C0;
            if (adapter != a84Var) {
                i84Var.H0.setAdapter(a84Var);
            }
            d84Var.f();
            return;
        }
        byte b = 1;
        int i = d84Var.Q + 1;
        d84Var.Q = i;
        this.b = i;
        this.a = d84Var.R;
        d84Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        i84Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new r54(this, b), new b84(this, b));
        } else {
            Utilities.B(new r54(this, b), new b84(this, (byte) 2), new b84(this, (byte) 3), new b84(this, (byte) 4), new b84(this, (byte) 5), new b84(this, (byte) 6), new b84(this, (byte) 7));
        }
    }
}
