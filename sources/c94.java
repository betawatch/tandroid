// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c94 implements Runnable {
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
    public final /* synthetic */ d94 x;

    public c94(d94 d94Var) {
        this.x = d94Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] H0 = an.H0();
        c57.e0(this.x.U.g1).d2(false, H0.length == 0 ? "" : H0[0], this.a, new l82((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        d94 d94Var = this.x;
        i94 i94Var = d94Var.U;
        if (TextUtils.isEmpty(d94Var.R)) {
            un9 adapter = i94Var.H0.getAdapter();
            a94 a94Var = i94Var.C0;
            if (adapter != a94Var) {
                i94Var.H0.setAdapter(a94Var);
            }
            d94Var.f();
            return;
        }
        byte b = 1;
        int i = d94Var.Q + 1;
        d94Var.Q = i;
        this.b = i;
        this.a = d94Var.R;
        d94Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        i94Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new r64(this, b), new b94(this, b));
        } else {
            Utilities.B(new r64(this, b), new b94(this, (byte) 2), new b94(this, (byte) 3), new b94(this, (byte) 4), new b94(this, (byte) 5), new b94(this, (byte) 6), new b94(this, (byte) 7));
        }
    }
}
