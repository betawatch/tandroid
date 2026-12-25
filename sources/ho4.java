// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ho4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mnd mndVar;
        rnd rndVar;
        switch (this.a) {
            case 0:
                io4 io4Var = (io4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    no4 no4Var = io4Var.N;
                    no4Var.a = true;
                    no4Var.b = true;
                }
                if (z2) {
                    io4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(io4Var.e0 - currentTimeMillis) > 30) {
                    io4Var.e0 = currentTimeMillis;
                    io4Var.h0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (mndVar = zVar.R) != null && (rndVar = mndVar.g) != null && rndVar.w && !rndVar.x) {
                    rndVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
