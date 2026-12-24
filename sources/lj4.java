// default package

import android.graphics.Point;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ lj4(oj4 oj4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = oj4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                oj4 oj4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (oj4Var.X != i2 || oj4Var.Y != i3) {
                    oj4Var.X = i2;
                    oj4Var.Y = i3;
                    int o = hqa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = bm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (hqa.o() == 0 && ((i = oj4Var.X) > 1280 || oj4Var.Y > 1280)) {
                        oj4Var.X = i / 2;
                        oj4Var.Y /= 2;
                    }
                    int i5 = oj4Var.X;
                    if (i5 > i4 || oj4Var.Y > i4) {
                        int i6 = oj4Var.Y;
                        if (i5 > i6) {
                            oj4Var.Y = (int) (i6 / (i4 / i5));
                            oj4Var.X = i4;
                        } else {
                            oj4Var.X = (int) (i5 / (i4 / i6));
                            oj4Var.Y = i4;
                        }
                    }
                    oj4Var.a0 = false;
                    oj4Var.d();
                    oj4Var.e0.run();
                    break;
                }
                break;
            case 1:
                oj4 oj4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                oj4Var2.n = i7;
                oj4Var2.r = i8;
                break;
            default:
                oj4 oj4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                fn0 fn0Var = oj4Var3.J;
                fn0Var.l = i9;
                fn0Var.m = i10;
                break;
        }
    }
}
