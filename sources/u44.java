// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u44 implements Runnable {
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
    public final /* synthetic */ v44 x;

    public u44(v44 v44Var) {
        this.x = v44Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] G0 = bm.G0();
        dy6.d0(this.x.R.d1).c2(false, G0.length == 0 ? "" : G0[0], this.a, new x62((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        v44 v44Var = this.x;
        a54 a54Var = v44Var.R;
        if (TextUtils.isEmpty(v44Var.O)) {
            mf9 adapter = a54Var.E0.getAdapter();
            s44 s44Var = a54Var.z0;
            if (adapter != s44Var) {
                a54Var.E0.setAdapter(s44Var);
            }
            v44Var.f();
            return;
        }
        byte b = 1;
        int i = v44Var.N + 1;
        v44Var.N = i;
        this.b = i;
        this.a = v44Var.O;
        v44Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        a54Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new i24(this, b), new t44(this, b));
        } else {
            Utilities.B(new i24(this, b), new t44(this, (byte) 2), new t44(this, (byte) 3), new t44(this, (byte) 4), new t44(this, (byte) 5), new t44(this, (byte) 6), new t44(this, (byte) 7));
        }
    }
}
