// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bj4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q9d q9dVar;
        v9d v9dVar;
        switch (this.a) {
            case 0:
                cj4 cj4Var = (cj4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    gj4 gj4Var = cj4Var.K;
                    gj4Var.a = true;
                    gj4Var.b = true;
                }
                if (z2) {
                    cj4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(cj4Var.b0 - currentTimeMillis) > 30) {
                    cj4Var.b0 = currentTimeMillis;
                    cj4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (q9dVar = zVar.R) != null && (v9dVar = q9dVar.g) != null && v9dVar.w && !v9dVar.x) {
                    v9dVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
