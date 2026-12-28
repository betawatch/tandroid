// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kk4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lyf lyfVar;
        qyf qyfVar;
        switch (this.a) {
            case 0:
                lk4 lk4Var = (lk4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    pk4 pk4Var = lk4Var.N;
                    pk4Var.a = true;
                    pk4Var.b = true;
                }
                if (z2) {
                    lk4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(lk4Var.e0 - currentTimeMillis) > 30) {
                    lk4Var.e0 = currentTimeMillis;
                    lk4Var.h0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (lyfVar = zVar.R) != null && (qyfVar = lyfVar.g) != null && qyfVar.w && !qyfVar.x) {
                    qyfVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
