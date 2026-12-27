// default package

import android.graphics.Point;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ ao4(do4 do4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = do4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                do4 do4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (do4Var.a0 != i2 || do4Var.b0 != i3) {
                    do4Var.a0 = i2;
                    do4Var.b0 = i3;
                    int o = pxa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = an.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (pxa.o() == 0 && ((i = do4Var.a0) > 1280 || do4Var.b0 > 1280)) {
                        do4Var.a0 = i / 2;
                        do4Var.b0 /= 2;
                    }
                    int i5 = do4Var.a0;
                    if (i5 > i4 || do4Var.b0 > i4) {
                        int i6 = do4Var.b0;
                        if (i5 > i6) {
                            do4Var.b0 = (int) (i6 / (i4 / i5));
                            do4Var.a0 = i4;
                        } else {
                            do4Var.a0 = (int) (i5 / (i4 / i6));
                            do4Var.b0 = i4;
                        }
                    }
                    do4Var.d0 = false;
                    do4Var.d();
                    do4Var.h0.run();
                    break;
                }
                break;
            case 1:
                do4 do4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                do4Var2.n = i7;
                do4Var2.r = i8;
                break;
            default:
                do4 do4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                uo0 uo0Var = do4Var3.M;
                uo0Var.l = i9;
                uo0Var.m = i10;
                break;
        }
    }
}
