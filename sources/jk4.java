// default package

import android.graphics.Point;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ jk4(mk4 mk4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = mk4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                mk4 mk4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (mk4Var.a0 != i2 || mk4Var.b0 != i3) {
                    mk4Var.a0 = i2;
                    mk4Var.b0 = i3;
                    int o = apa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = nm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (apa.o() == 0 && ((i = mk4Var.a0) > 1280 || mk4Var.b0 > 1280)) {
                        mk4Var.a0 = i / 2;
                        mk4Var.b0 /= 2;
                    }
                    int i5 = mk4Var.a0;
                    if (i5 > i4 || mk4Var.b0 > i4) {
                        int i6 = mk4Var.b0;
                        if (i5 > i6) {
                            mk4Var.b0 = (int) (i6 / (i4 / i5));
                            mk4Var.a0 = i4;
                        } else {
                            mk4Var.a0 = (int) (i5 / (i4 / i6));
                            mk4Var.b0 = i4;
                        }
                    }
                    mk4Var.d0 = false;
                    mk4Var.d();
                    mk4Var.h0.run();
                    break;
                }
                break;
            case 1:
                mk4 mk4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                mk4Var2.n = i7;
                mk4Var2.r = i8;
                break;
            default:
                mk4 mk4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                yn0 yn0Var = mk4Var3.M;
                yn0Var.l = i9;
                yn0Var.m = i10;
                break;
        }
    }
}
