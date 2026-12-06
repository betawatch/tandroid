// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q44 implements Runnable {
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
    public final /* synthetic */ r44 x;

    public q44(r44 r44Var) {
        this.x = r44Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] G0 = ul.G0();
        yw6.d0(this.x.R.d1).c2(false, G0.length == 0 ? "" : G0[0], this.a, new t62((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        r44 r44Var = this.x;
        w44 w44Var = r44Var.R;
        if (TextUtils.isEmpty(r44Var.O)) {
            ie9 adapter = w44Var.E0.getAdapter();
            o44 o44Var = w44Var.z0;
            if (adapter != o44Var) {
                w44Var.E0.setAdapter(o44Var);
            }
            r44Var.f();
            return;
        }
        byte b = 1;
        int i = r44Var.N + 1;
        r44Var.N = i;
        this.b = i;
        this.a = r44Var.O;
        r44Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        w44Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new d24(this, b), new p44(this, b));
        } else {
            Utilities.B(new d24(this, b), new p44(this, (byte) 2), new p44(this, (byte) 3), new p44(this, (byte) 4), new p44(this, (byte) 5), new p44(this, (byte) 6), new p44(this, (byte) 7));
        }
    }
}
