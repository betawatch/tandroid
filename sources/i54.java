// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i54 implements Runnable {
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
    public final /* synthetic */ j54 x;

    public i54(j54 j54Var) {
        this.x = j54Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] G0 = bm.G0();
        py6.d0(this.x.R.d1).c2(false, G0.length == 0 ? "" : G0[0], this.a, new u62((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j54 j54Var = this.x;
        o54 o54Var = j54Var.R;
        if (TextUtils.isEmpty(j54Var.O)) {
            ig9 adapter = o54Var.E0.getAdapter();
            g54 g54Var = o54Var.z0;
            if (adapter != g54Var) {
                o54Var.E0.setAdapter(g54Var);
            }
            j54Var.f();
            return;
        }
        byte b = 1;
        int i = j54Var.N + 1;
        j54Var.N = i;
        this.b = i;
        this.a = j54Var.O;
        j54Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        o54Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new v24(this, b), new h54(this, b));
        } else {
            Utilities.B(new v24(this, b), new h54(this, (byte) 2), new h54(this, (byte) 3), new h54(this, (byte) 4), new h54(this, (byte) 5), new h54(this, (byte) 6), new h54(this, (byte) 7));
        }
    }
}
