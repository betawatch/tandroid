// default package

import android.graphics.Point;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ sg4(vg4 vg4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = vg4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                vg4 vg4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (vg4Var.X != i2 || vg4Var.Y != i3) {
                    vg4Var.X = i2;
                    vg4Var.Y = i3;
                    int o = rha.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = hm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (rha.o() == 0 && ((i = vg4Var.X) > 1280 || vg4Var.Y > 1280)) {
                        vg4Var.X = i / 2;
                        vg4Var.Y /= 2;
                    }
                    int i5 = vg4Var.X;
                    if (i5 > i4 || vg4Var.Y > i4) {
                        int i6 = vg4Var.Y;
                        if (i5 > i6) {
                            vg4Var.Y = (int) (i6 / (i4 / i5));
                            vg4Var.X = i4;
                        } else {
                            vg4Var.X = (int) (i5 / (i4 / i6));
                            vg4Var.Y = i4;
                        }
                    }
                    vg4Var.a0 = false;
                    vg4Var.d();
                    vg4Var.e0.run();
                    break;
                }
                break;
            case 1:
                vg4 vg4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                vg4Var2.n = i7;
                vg4Var2.r = i8;
                break;
            default:
                vg4 vg4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                ym0 ym0Var = vg4Var3.J;
                ym0Var.l = i9;
                ym0Var.m = i10;
                break;
        }
    }
}
