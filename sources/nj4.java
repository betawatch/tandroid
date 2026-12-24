// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nj4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ffd ffdVar;
        kfd kfdVar;
        switch (this.a) {
            case 0:
                oj4 oj4Var = (oj4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    rj4 rj4Var = oj4Var.K;
                    rj4Var.a = true;
                    rj4Var.b = true;
                }
                if (z2) {
                    oj4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(oj4Var.b0 - currentTimeMillis) > 30) {
                    oj4Var.b0 = currentTimeMillis;
                    oj4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (ffdVar = zVar.R) != null && (kfdVar = ffdVar.g) != null && kfdVar.w && !kfdVar.x) {
                    kfdVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
