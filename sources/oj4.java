// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oj4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kbd kbdVar;
        pbd pbdVar;
        switch (this.a) {
            case 0:
                pj4 pj4Var = (pj4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    sj4 sj4Var = pj4Var.K;
                    sj4Var.a = true;
                    sj4Var.b = true;
                }
                if (z2) {
                    pj4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(pj4Var.b0 - currentTimeMillis) > 30) {
                    pj4Var.b0 = currentTimeMillis;
                    pj4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (kbdVar = zVar.R) != null && (pbdVar = kbdVar.g) != null && pbdVar.w && !pbdVar.x) {
                    pbdVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
