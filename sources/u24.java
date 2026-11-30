// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u24 implements Runnable {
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
    public final /* synthetic */ v24 x;

    public u24(v24 v24Var) {
        this.x = v24Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] G0 = hl.G0();
        qu6.d0(this.x.R.d1).c2(false, G0.length == 0 ? "" : G0[0], this.a, new j52((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        v24 v24Var = this.x;
        a34 a34Var = v24Var.R;
        if (TextUtils.isEmpty(v24Var.O)) {
            xa9 adapter = a34Var.E0.getAdapter();
            s24 s24Var = a34Var.z0;
            if (adapter != s24Var) {
                a34Var.E0.setAdapter(s24Var);
            }
            v24Var.f();
            return;
        }
        byte b = 1;
        int i = v24Var.N + 1;
        v24Var.N = i;
        this.b = i;
        this.a = v24Var.O;
        v24Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        a34Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new h04(this, b), new t24(this, b));
        } else {
            Utilities.B(new h04(this, b), new t24(this, (byte) 2), new t24(this, (byte) 3), new t24(this, (byte) 4), new t24(this, (byte) 5), new t24(this, (byte) 6), new t24(this, (byte) 7));
        }
    }
}
