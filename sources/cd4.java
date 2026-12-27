// default package

import android.content.Context;
import android.os.Looper;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cd4 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final rzb b;
    public hyb c;
    public hyb d;
    public hyb e;
    public hyb f;
    public final m20 g;
    public final i61 h;
    public Looper i;
    public final int j;
    public final c20 k;
    public final boolean l;
    public final boolean m;
    public final cga n;
    public final cca o;
    public final short p;
    public final short q;
    public final short r;
    public final nh3 s;
    public final short t;
    public final short u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        E = ufe.S() ? (short) 30000 : (short) 10000;
        F = true;
    }

    public cd4(Context context, hyb hybVar, hyb hybVar2) {
        m20 m20Var = new m20(context, (byte) 4);
        d70 d70Var = new d70((byte) 3);
        m20 m20Var2 = new m20(context, (byte) 5);
        i61 i61Var = new i61((byte) 6);
        context.getClass();
        this.a = context;
        this.c = hybVar;
        this.d = hybVar2;
        this.e = m20Var;
        this.f = d70Var;
        this.g = m20Var2;
        this.h = i61Var;
        this.i = ufe.B();
        this.k = c20.i;
        this.l = true;
        this.m = true;
        this.n = cga.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = cca.b;
        this.s = new nh3(ufe.X(20L), ufe.X(500L));
        this.b = rzb.a;
        this.t = (short) 500;
        this.u = (short) 2000;
        this.v = 600000;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        boolean z = F;
        this.w = z ? E : (short) 2147483647;
        this.x = z ? 60000 : i;
        this.y = 600000;
        this.z = true;
        this.B = "";
        this.j = -1000;
        new hoh();
        this.C = true;
        this.D = true;
    }

    public final sd4 a() {
        v2h.q(!this.A);
        this.A = true;
        return new sd4(this);
    }

    public final void b() {
        v2h.q(!this.A);
        this.C = false;
    }

    public final void c(ph3 ph3Var) {
        v2h.q(!this.A);
        ph3Var.getClass();
        this.f = new sh3(ph3Var, (byte) 1);
    }

    public final void d(aj3 aj3Var) {
        v2h.q(!this.A);
        aj3Var.getClass();
        this.e = new sh3(aj3Var, (byte) 3);
    }

    public cd4(Context context, dr9 dr9Var) {
        this(context, new sh3(dr9Var, (byte) 5), new m20(context, (byte) 1));
    }

    public cd4(Context context) {
        this(context, new m20(context, (byte) 2), new m20(context, (byte) 3));
    }
}
