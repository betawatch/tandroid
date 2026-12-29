// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o54 implements Runnable {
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
    public final /* synthetic */ p54 x;

    public o54(p54 p54Var) {
        this.x = p54Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] H0 = nm.H0();
        zz6.e0(this.x.U.g1).d2(false, H0.length == 0 ? "" : H0[0], this.a, new n62((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        p54 p54Var = this.x;
        u54 u54Var = p54Var.U;
        if (TextUtils.isEmpty(p54Var.R)) {
            gh9 adapter = u54Var.H0.getAdapter();
            m54 m54Var = u54Var.C0;
            if (adapter != m54Var) {
                u54Var.H0.setAdapter(m54Var);
            }
            p54Var.f();
            return;
        }
        byte b = 1;
        int i = p54Var.Q + 1;
        p54Var.Q = i;
        this.b = i;
        this.a = p54Var.R;
        p54Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        u54Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.C(new m34(this, b), new n54(this, b));
        } else {
            Utilities.C(new m34(this, b), new n54(this, (byte) 2), new n54(this, (byte) 3), new n54(this, (byte) 4), new n54(this, (byte) 5), new n54(this, (byte) 6), new n54(this, (byte) 7));
        }
    }
}
