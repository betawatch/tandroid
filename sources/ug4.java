// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ug4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y3d y3dVar;
        d4d d4dVar;
        switch (this.a) {
            case 0:
                vg4 vg4Var = (vg4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    yg4 yg4Var = vg4Var.K;
                    yg4Var.a = true;
                    yg4Var.b = true;
                }
                if (z2) {
                    vg4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(vg4Var.b0 - currentTimeMillis) > 30) {
                    vg4Var.b0 = currentTimeMillis;
                    vg4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (y3dVar = zVar.R) != null && (d4dVar = y3dVar.g) != null && d4dVar.w && !d4dVar.x) {
                    d4dVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
