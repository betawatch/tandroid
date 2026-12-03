// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class h84 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final rmb b;
    public ilb c;
    public final ilb d;
    public ilb e;
    public ilb f;
    public final z00 g;
    public final o41 h;
    public Looper i;
    public final int j;
    public final o00 k;
    public final boolean l;
    public final boolean m;
    public final l4a n;
    public final p0a o;
    public final short p;
    public final short q;
    public final short r;
    public final ce3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        String str = hic.a;
        String c = gyd.c(Build.DEVICE);
        E = (c.contains("emulator") || c.contains("emu64a") || c.contains("emu64x") || c.contains("generic") || c.contains("vsoc")) ? (short) 30000 : (short) 10000;
        F = true;
    }

    public h84(Context context, ilb ilbVar, ilb ilbVar2) {
        z00 z00Var = new z00(context, (byte) 4);
        j50 j50Var = new j50((byte) 3);
        z00 z00Var2 = new z00(context, (byte) 5);
        o41 o41Var = new o41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = ilbVar;
        this.d = ilbVar2;
        this.e = z00Var;
        this.f = j50Var;
        this.g = z00Var2;
        this.h = o41Var;
        this.i = hic.z();
        this.k = o00.i;
        this.l = true;
        this.m = true;
        this.n = l4a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = p0a.b;
        this.s = new ce3(hic.T(20L), hic.T(500L));
        this.b = rmb.a;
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
        new hl2();
        this.C = true;
        this.D = true;
    }

    public final u84 a() {
        v2f.p(!this.A);
        this.A = true;
        return new u84(this);
    }

    public final void b(ee3 ee3Var) {
        v2f.p(!this.A);
        this.f = new he3(ee3Var, (byte) 1);
    }

    public h84(Context context) {
        this(context, new z00(context, (byte) 2), new z00(context, (byte) 3));
    }
}
