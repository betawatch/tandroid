// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class q34 implements Runnable {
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
    public final /* synthetic */ r34 x;

    public q34(r34 r34Var) {
        this.x = r34Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] G0 = gl.G0();
        nv6.d0(this.x.R.d1).c2(false, G0.length == 0 ? "" : G0[0], this.a, new b62((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        r34 r34Var = this.x;
        w34 w34Var = r34Var.R;
        if (TextUtils.isEmpty(r34Var.O)) {
            cc9 adapter = w34Var.E0.getAdapter();
            o34 o34Var = w34Var.z0;
            if (adapter != o34Var) {
                w34Var.E0.setAdapter(o34Var);
            }
            r34Var.f();
            return;
        }
        byte b = 1;
        int i = r34Var.N + 1;
        r34Var.N = i;
        this.b = i;
        this.a = r34Var.O;
        r34Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        w34Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new d14(this, b), new p34(this, b));
        } else {
            Utilities.B(new d14(this, b), new p34(this, (byte) 2), new p34(this, (byte) 3), new p34(this, (byte) 4), new p34(this, (byte) 5), new p34(this, (byte) 6), new p34(this, (byte) 7));
        }
    }
}
