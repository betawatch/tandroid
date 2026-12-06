// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k84 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final mob b;
    public dnb c;
    public final dnb d;
    public dnb e;
    public dnb f;
    public final e10 g;
    public final t41 h;
    public Looper i;
    public final int j;
    public final t00 k;
    public final boolean l;
    public final boolean m;
    public final d6a n;
    public final h2a o;
    public final short p;
    public final short q;
    public final short r;
    public final he3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        String str = dkc.a;
        String c = a0e.c(Build.DEVICE);
        E = (c.contains("emulator") || c.contains("emu64a") || c.contains("emu64x") || c.contains("generic") || c.contains("vsoc")) ? (short) 30000 : (short) 10000;
        F = true;
    }

    public k84(Context context, dnb dnbVar, dnb dnbVar2) {
        e10 e10Var = new e10(context, (byte) 4);
        o50 o50Var = new o50((byte) 3);
        e10 e10Var2 = new e10(context, (byte) 5);
        t41 t41Var = new t41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = dnbVar;
        this.d = dnbVar2;
        this.e = e10Var;
        this.f = o50Var;
        this.g = e10Var2;
        this.h = t41Var;
        this.i = dkc.z();
        this.k = t00.i;
        this.l = true;
        this.m = true;
        this.n = d6a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = h2a.b;
        this.s = new he3(dkc.T(20L), dkc.T(500L));
        this.b = mob.a;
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
        new ll2();
        this.C = true;
        this.D = true;
    }

    public final x84 a() {
        u4f.p(!this.A);
        this.A = true;
        return new x84(this);
    }

    public final void b(je3 je3Var) {
        u4f.p(!this.A);
        this.f = new me3(je3Var, (byte) 1);
    }

    public k84(Context context) {
        this(context, new e10(context, (byte) 2), new e10(context, (byte) 3));
    }
}
