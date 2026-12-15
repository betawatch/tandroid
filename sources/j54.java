// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class j54 implements Runnable {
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
    public final /* synthetic */ k54 x;

    public j54(k54 k54Var) {
        this.x = k54Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] G0 = bm.G0();
        qy6.d0(this.x.R.d1).c2(false, G0.length == 0 ? "" : G0[0], this.a, new u62((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        k54 k54Var = this.x;
        p54 p54Var = k54Var.R;
        if (TextUtils.isEmpty(k54Var.O)) {
            jg9 adapter = p54Var.E0.getAdapter();
            h54 h54Var = p54Var.z0;
            if (adapter != h54Var) {
                p54Var.E0.setAdapter(h54Var);
            }
            k54Var.f();
            return;
        }
        byte b = 1;
        int i = k54Var.N + 1;
        k54Var.N = i;
        this.b = i;
        this.a = k54Var.O;
        k54Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        p54Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new w24(this, b), new i54(this, b));
        } else {
            Utilities.B(new w24(this, b), new i54(this, (byte) 2), new i54(this, (byte) 3), new i54(this, (byte) 4), new i54(this, (byte) 5), new i54(this, (byte) 6), new i54(this, (byte) 7));
        }
    }
}
