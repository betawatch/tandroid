// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s44 implements Runnable {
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
    public final /* synthetic */ t44 x;

    public s44(t44 t44Var) {
        this.x = t44Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] G0 = am.G0();
        rx6.d0(this.x.R.d1).c2(false, G0.length == 0 ? "" : G0[0], this.a, new u62((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        t44 t44Var = this.x;
        y44 y44Var = t44Var.R;
        if (TextUtils.isEmpty(t44Var.O)) {
            df9 adapter = y44Var.E0.getAdapter();
            q44 q44Var = y44Var.z0;
            if (adapter != q44Var) {
                y44Var.E0.setAdapter(q44Var);
            }
            t44Var.f();
            return;
        }
        byte b = 1;
        int i = t44Var.N + 1;
        t44Var.N = i;
        this.b = i;
        this.a = t44Var.O;
        t44Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        y44Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new g24(this, b), new r44(this, b));
        } else {
            Utilities.B(new g24(this, b), new r44(this, (byte) 2), new r44(this, (byte) 3), new r44(this, (byte) 4), new r44(this, (byte) 5), new r44(this, (byte) 6), new r44(this, (byte) 7));
        }
    }
}
