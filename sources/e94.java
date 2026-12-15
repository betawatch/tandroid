// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e94 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final crb b;
    public tpb c;
    public final tpb d;
    public tpb e;
    public tpb f;
    public final j10 g;
    public final y41 h;
    public Looper i;
    public final int j;
    public final y00 k;
    public final boolean l;
    public final boolean m;
    public final b8a n;
    public final f4a o;
    public final short p;
    public final short q;
    public final short r;
    public final ye3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        String str = smc.a;
        String c = t2e.c(Build.DEVICE);
        E = (c.contains("emulator") || c.contains("emu64a") || c.contains("emu64x") || c.contains("generic") || c.contains("vsoc")) ? (short) 30000 : (short) 10000;
        F = true;
    }

    public e94(Context context, tpb tpbVar, tpb tpbVar2) {
        j10 j10Var = new j10(context, (byte) 4);
        u50 u50Var = new u50((byte) 3);
        j10 j10Var2 = new j10(context, (byte) 5);
        y41 y41Var = new y41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = tpbVar;
        this.d = tpbVar2;
        this.e = j10Var;
        this.f = u50Var;
        this.g = j10Var2;
        this.h = y41Var;
        this.i = smc.z();
        this.k = y00.i;
        this.l = true;
        this.m = true;
        this.n = b8a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = f4a.b;
        this.s = new ye3(smc.T(20L), smc.T(500L));
        this.b = crb.a;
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
        new bm2();
        this.C = true;
        this.D = true;
    }

    public final r94 a() {
        o7f.p(!this.A);
        this.A = true;
        return new r94(this);
    }

    public final void b(af3 af3Var) {
        o7f.p(!this.A);
        this.f = new df3(af3Var, (byte) 1);
    }

    public e94(Context context) {
        this(context, new j10(context, (byte) 2), new j10(context, (byte) 3));
    }
}
