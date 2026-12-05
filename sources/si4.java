// default package

import android.graphics.Point;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ si4(vi4 vi4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = vi4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                vi4 vi4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (vi4Var.X != i2 || vi4Var.Y != i3) {
                    vi4Var.X = i2;
                    vi4Var.Y = i3;
                    int o = tla.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = pl.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (tla.o() == 0 && ((i = vi4Var.X) > 1280 || vi4Var.Y > 1280)) {
                        vi4Var.X = i / 2;
                        vi4Var.Y /= 2;
                    }
                    int i5 = vi4Var.X;
                    if (i5 > i4 || vi4Var.Y > i4) {
                        int i6 = vi4Var.Y;
                        if (i5 > i6) {
                            vi4Var.Y = (int) (i6 / (i4 / i5));
                            vi4Var.X = i4;
                        } else {
                            vi4Var.X = (int) (i5 / (i4 / i6));
                            vi4Var.Y = i4;
                        }
                    }
                    vi4Var.a0 = false;
                    vi4Var.d();
                    vi4Var.e0.run();
                    break;
                }
                break;
            case 1:
                vi4 vi4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                vi4Var2.n = i7;
                vi4Var2.r = i8;
                break;
            default:
                vi4 vi4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                wm0 wm0Var = vi4Var3.J;
                wm0Var.l = i9;
                wm0Var.m = i10;
                break;
        }
    }
}
