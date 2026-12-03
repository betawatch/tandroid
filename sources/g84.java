// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g84 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final qmb b;
    public hlb c;
    public final hlb d;
    public hlb e;
    public hlb f;
    public final y00 g;
    public final n41 h;
    public Looper i;
    public final int j;
    public final n00 k;
    public final boolean l;
    public final boolean m;
    public final k4a n;
    public final o0a o;
    public final short p;
    public final short q;
    public final short r;
    public final be3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        String str = gic.a;
        String c = gyd.c(Build.DEVICE);
        E = (c.contains("emulator") || c.contains("emu64a") || c.contains("emu64x") || c.contains("generic") || c.contains("vsoc")) ? (short) 30000 : (short) 10000;
        F = true;
    }

    public g84(Context context, hlb hlbVar, hlb hlbVar2) {
        y00 y00Var = new y00(context, (byte) 4);
        i50 i50Var = new i50((byte) 3);
        y00 y00Var2 = new y00(context, (byte) 5);
        n41 n41Var = new n41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = hlbVar;
        this.d = hlbVar2;
        this.e = y00Var;
        this.f = i50Var;
        this.g = y00Var2;
        this.h = n41Var;
        this.i = gic.z();
        this.k = n00.i;
        this.l = true;
        this.m = true;
        this.n = k4a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = o0a.b;
        this.s = new be3(gic.T(20L), gic.T(500L));
        this.b = qmb.a;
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
        new gl2();
        this.C = true;
        this.D = true;
    }

    public final t84 a() {
        v2f.p(!this.A);
        this.A = true;
        return new t84(this);
    }

    public final void b(de3 de3Var) {
        v2f.p(!this.A);
        this.f = new ge3(de3Var, (byte) 1);
    }

    public g84(Context context) {
        this(context, new y00(context, (byte) 2), new y00(context, (byte) 3));
    }
}
