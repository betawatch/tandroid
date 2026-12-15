// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rj4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xbd xbdVar;
        ccd ccdVar;
        switch (this.a) {
            case 0:
                sj4 sj4Var = (sj4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    vj4 vj4Var = sj4Var.K;
                    vj4Var.a = true;
                    vj4Var.b = true;
                }
                if (z2) {
                    sj4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(sj4Var.b0 - currentTimeMillis) > 30) {
                    sj4Var.b0 = currentTimeMillis;
                    sj4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (xbdVar = zVar.R) != null && (ccdVar = xbdVar.g) != null && ccdVar.w && !ccdVar.x) {
                    ccdVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
