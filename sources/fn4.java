// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fn4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hmd hmdVar;
        mmd mmdVar;
        switch (this.a) {
            case 0:
                gn4 gn4Var = (gn4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    ln4 ln4Var = gn4Var.N;
                    ln4Var.a = true;
                    ln4Var.b = true;
                }
                if (z2) {
                    gn4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(gn4Var.e0 - currentTimeMillis) > 30) {
                    gn4Var.e0 = currentTimeMillis;
                    gn4Var.h0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (hmdVar = zVar.R) != null && (mmdVar = hmdVar.g) != null && mmdVar.w && !mmdVar.x) {
                    mmdVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
