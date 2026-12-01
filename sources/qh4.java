// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qh4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j6d j6dVar;
        o6d o6dVar;
        switch (this.a) {
            case 0:
                rh4 rh4Var = (rh4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    vh4 vh4Var = rh4Var.K;
                    vh4Var.a = true;
                    vh4Var.b = true;
                }
                if (z2) {
                    rh4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(rh4Var.b0 - currentTimeMillis) > 30) {
                    rh4Var.b0 = currentTimeMillis;
                    rh4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (j6dVar = zVar.R) != null && (o6dVar = j6dVar.g) != null && o6dVar.w && !o6dVar.x) {
                    o6dVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
