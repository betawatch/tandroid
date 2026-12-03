// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ki4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i7d i7dVar;
        n7d n7dVar;
        switch (this.a) {
            case 0:
                li4 li4Var = (li4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    oi4 oi4Var = li4Var.K;
                    oi4Var.a = true;
                    oi4Var.b = true;
                }
                if (z2) {
                    li4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(li4Var.b0 - currentTimeMillis) > 30) {
                    li4Var.b0 = currentTimeMillis;
                    li4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (i7dVar = zVar.R) != null && (n7dVar = i7dVar.g) != null && n7dVar.w && !n7dVar.x) {
                    n7dVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
