// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bo4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m6f m6fVar;
        r6f r6fVar;
        switch (this.a) {
            case 0:
                co4 co4Var = (co4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    fo4 fo4Var = co4Var.N;
                    fo4Var.a = true;
                    fo4Var.b = true;
                }
                if (z2) {
                    co4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(co4Var.e0 - currentTimeMillis) > 30) {
                    co4Var.e0 = currentTimeMillis;
                    co4Var.h0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (m6fVar = zVar.R) != null && (r6fVar = m6fVar.g) != null && r6fVar.w && !r6fVar.x) {
                    r6fVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
