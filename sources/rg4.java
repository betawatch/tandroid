// default package

import android.graphics.Point;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ rg4(ug4 ug4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ug4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                ug4 ug4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (ug4Var.X != i2 || ug4Var.Y != i3) {
                    ug4Var.X = i2;
                    ug4Var.Y = i3;
                    int o = qia.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = hl.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (qia.o() == 0 && ((i = ug4Var.X) > 1280 || ug4Var.Y > 1280)) {
                        ug4Var.X = i / 2;
                        ug4Var.Y /= 2;
                    }
                    int i5 = ug4Var.X;
                    if (i5 > i4 || ug4Var.Y > i4) {
                        int i6 = ug4Var.Y;
                        if (i5 > i6) {
                            ug4Var.Y = (int) (i6 / (i4 / i5));
                            ug4Var.X = i4;
                        } else {
                            ug4Var.X = (int) (i5 / (i4 / i6));
                            ug4Var.Y = i4;
                        }
                    }
                    ug4Var.a0 = false;
                    ug4Var.d();
                    ug4Var.e0.run();
                    break;
                }
                break;
            case 1:
                ug4 ug4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                ug4Var2.n = i7;
                ug4Var2.r = i8;
                break;
            default:
                ug4 ug4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                yl0 yl0Var = ug4Var3.J;
                yl0Var.l = i9;
                yl0Var.m = i10;
                break;
        }
    }
}
