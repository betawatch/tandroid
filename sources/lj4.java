// default package

import android.graphics.Point;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ lj4(pj4 pj4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = pj4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                pj4 pj4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (pj4Var.X != i2 || pj4Var.Y != i3) {
                    pj4Var.X = i2;
                    pj4Var.Y = i3;
                    int o = doa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = bm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (doa.o() == 0 && ((i = pj4Var.X) > 1280 || pj4Var.Y > 1280)) {
                        pj4Var.X = i / 2;
                        pj4Var.Y /= 2;
                    }
                    int i5 = pj4Var.X;
                    if (i5 > i4 || pj4Var.Y > i4) {
                        int i6 = pj4Var.Y;
                        if (i5 > i6) {
                            pj4Var.Y = (int) (i6 / (i4 / i5));
                            pj4Var.X = i4;
                        } else {
                            pj4Var.X = (int) (i5 / (i4 / i6));
                            pj4Var.Y = i4;
                        }
                    }
                    pj4Var.a0 = false;
                    pj4Var.d();
                    pj4Var.e0.run();
                    break;
                }
                break;
            case 1:
                pj4 pj4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                pj4Var2.n = i7;
                pj4Var2.r = i8;
                break;
            default:
                pj4 pj4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                hn0 hn0Var = pj4Var3.J;
                hn0Var.l = i9;
                hn0Var.m = i10;
                break;
        }
    }
}
