// default package

import android.graphics.Point;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ nj4(rj4 rj4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = rj4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                rj4 rj4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (rj4Var.X != i2 || rj4Var.Y != i3) {
                    rj4Var.X = i2;
                    rj4Var.Y = i3;
                    int o = goa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = bm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (goa.o() == 0 && ((i = rj4Var.X) > 1280 || rj4Var.Y > 1280)) {
                        rj4Var.X = i / 2;
                        rj4Var.Y /= 2;
                    }
                    int i5 = rj4Var.X;
                    if (i5 > i4 || rj4Var.Y > i4) {
                        int i6 = rj4Var.Y;
                        if (i5 > i6) {
                            rj4Var.Y = (int) (i6 / (i4 / i5));
                            rj4Var.X = i4;
                        } else {
                            rj4Var.X = (int) (i5 / (i4 / i6));
                            rj4Var.Y = i4;
                        }
                    }
                    rj4Var.a0 = false;
                    rj4Var.d();
                    rj4Var.e0.run();
                    break;
                }
                break;
            case 1:
                rj4 rj4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                rj4Var2.n = i7;
                rj4Var2.r = i8;
                break;
            default:
                rj4 rj4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                hn0 hn0Var = rj4Var3.J;
                hn0Var.l = i9;
                hn0Var.m = i10;
                break;
        }
    }
}
