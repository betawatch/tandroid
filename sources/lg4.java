// default package

import android.graphics.Point;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ lg4(og4 og4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = og4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                og4 og4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (og4Var.X != i2 || og4Var.Y != i3) {
                    og4Var.X = i2;
                    og4Var.Y = i3;
                    int o = kha.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = gl.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (kha.o() == 0 && ((i = og4Var.X) > 1280 || og4Var.Y > 1280)) {
                        og4Var.X = i / 2;
                        og4Var.Y /= 2;
                    }
                    int i5 = og4Var.X;
                    if (i5 > i4 || og4Var.Y > i4) {
                        int i6 = og4Var.Y;
                        if (i5 > i6) {
                            og4Var.Y = (int) (i6 / (i4 / i5));
                            og4Var.X = i4;
                        } else {
                            og4Var.X = (int) (i5 / (i4 / i6));
                            og4Var.Y = i4;
                        }
                    }
                    og4Var.a0 = false;
                    og4Var.d();
                    og4Var.e0.run();
                    break;
                }
                break;
            case 1:
                og4 og4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                og4Var2.n = i7;
                og4Var2.r = i8;
                break;
            default:
                og4 og4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                yl0 yl0Var = og4Var3.J;
                yl0Var.l = i9;
                yl0Var.m = i10;
                break;
        }
    }
}
