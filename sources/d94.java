// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d94 implements Runnable {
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
    public final /* synthetic */ e94 x;

    public d94(e94 e94Var) {
        this.x = e94Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] H0 = an.H0();
        q57.e0(this.x.U.g1).d2(false, H0.length == 0 ? "" : H0[0], this.a, new m82((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        e94 e94Var = this.x;
        j94 j94Var = e94Var.U;
        if (TextUtils.isEmpty(e94Var.R)) {
            to9 adapter = j94Var.H0.getAdapter();
            b94 b94Var = j94Var.C0;
            if (adapter != b94Var) {
                j94Var.H0.setAdapter(b94Var);
            }
            e94Var.f();
            return;
        }
        byte b = 1;
        int i = e94Var.Q + 1;
        e94Var.Q = i;
        this.b = i;
        this.a = e94Var.R;
        e94Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        j94Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new s64(this, b), new c94(this, b));
        } else {
            Utilities.B(new s64(this, b), new c94(this, (byte) 2), new c94(this, (byte) 3), new c94(this, (byte) 4), new c94(this, (byte) 5), new c94(this, (byte) 6), new c94(this, (byte) 7));
        }
    }
}
