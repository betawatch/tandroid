// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class h54 implements Runnable {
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
    public final /* synthetic */ i54 x;

    public h54(i54 i54Var) {
        this.x = i54Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] H0 = bm.H0();
        uz6.e0(this.x.R.d1).d2(false, H0.length == 0 ? "" : H0[0], this.a, new o62((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        i54 i54Var = this.x;
        n54 n54Var = i54Var.R;
        if (TextUtils.isEmpty(i54Var.O)) {
            gi9 adapter = n54Var.E0.getAdapter();
            f54 f54Var = n54Var.z0;
            if (adapter != f54Var) {
                n54Var.E0.setAdapter(f54Var);
            }
            i54Var.f();
            return;
        }
        byte b = 1;
        int i = i54Var.N + 1;
        i54Var.N = i;
        this.b = i;
        this.a = i54Var.O;
        i54Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        n54Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new v24(this, b), new g54(this, b));
        } else {
            Utilities.B(new v24(this, b), new g54(this, (byte) 2), new g54(this, (byte) 3), new g54(this, (byte) 4), new g54(this, (byte) 5), new g54(this, (byte) 6), new g54(this, (byte) 7));
        }
    }
}
