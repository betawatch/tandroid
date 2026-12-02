// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ph4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k6d k6dVar;
        p6d p6dVar;
        switch (this.a) {
            case 0:
                qh4 qh4Var = (qh4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    uh4 uh4Var = qh4Var.K;
                    uh4Var.a = true;
                    uh4Var.b = true;
                }
                if (z2) {
                    qh4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(qh4Var.b0 - currentTimeMillis) > 30) {
                    qh4Var.b0 = currentTimeMillis;
                    qh4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (k6dVar = zVar.R) != null && (p6dVar = k6dVar.g) != null && p6dVar.w && !p6dVar.x) {
                    p6dVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
