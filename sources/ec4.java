// default package

import android.content.Context;
import android.os.Looper;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ec4 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final dzb b;
    public sxb c;
    public sxb d;
    public sxb e;
    public sxb f;
    public final o10 g;
    public final p51 h;
    public Looper i;
    public final int j;
    public final e10 k;
    public final boolean l;
    public final boolean m;
    public final tfa n;
    public final vba o;
    public final short p;
    public final short q;
    public final short r;
    public final sg3 s;
    public final short t;
    public final short u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        E = ovc.S() ? (short) 30000 : (short) 10000;
        F = true;
    }

    public ec4(Context context, sxb sxbVar, sxb sxbVar2) {
        o10 o10Var = new o10(context, (byte) 4);
        f60 f60Var = new f60((byte) 3);
        o10 o10Var2 = new o10(context, (byte) 5);
        p51 p51Var = new p51((byte) 6);
        context.getClass();
        this.a = context;
        this.c = sxbVar;
        this.d = sxbVar2;
        this.e = o10Var;
        this.f = f60Var;
        this.g = o10Var2;
        this.h = p51Var;
        this.i = ovc.B();
        this.k = e10.i;
        this.l = true;
        this.m = true;
        this.n = tfa.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = vba.b;
        this.s = new sg3(ovc.X(20L), ovc.X(500L));
        this.b = dzb.a;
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
        new e4g();
        this.C = true;
        this.D = true;
    }

    public final vc4 a() {
        nif.q(!this.A);
        this.A = true;
        return new vc4(this);
    }

    public final void b() {
        nif.q(!this.A);
        this.C = false;
    }

    public final void c(ug3 ug3Var) {
        nif.q(!this.A);
        ug3Var.getClass();
        this.f = new xg3(ug3Var, (byte) 1);
    }

    public final void d(fi3 fi3Var) {
        nif.q(!this.A);
        fi3Var.getClass();
        this.e = new xg3(fi3Var, (byte) 3);
    }

    public ec4(Context context, qq9 qq9Var) {
        this(context, new xg3(qq9Var, (byte) 5), new o10(context, (byte) 1));
    }

    public ec4(Context context) {
        this(context, new o10(context, (byte) 2), new o10(context, (byte) 3));
    }
}
