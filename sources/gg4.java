// default package

import android.graphics.Point;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ gg4(jg4 jg4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = jg4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                jg4 jg4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (jg4Var.a0 != i2 || jg4Var.b0 != i3) {
                    jg4Var.a0 = i2;
                    jg4Var.b0 = i3;
                    int o = yda.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = pm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (yda.o() == 0 && ((i = jg4Var.a0) > 1280 || jg4Var.b0 > 1280)) {
                        jg4Var.a0 = i / 2;
                        jg4Var.b0 /= 2;
                    }
                    int i5 = jg4Var.a0;
                    if (i5 > i4 || jg4Var.b0 > i4) {
                        int i6 = jg4Var.b0;
                        if (i5 > i6) {
                            jg4Var.b0 = (int) (i6 / (i4 / i5));
                            jg4Var.a0 = i4;
                        } else {
                            jg4Var.a0 = (int) (i5 / (i4 / i6));
                            jg4Var.b0 = i4;
                        }
                    }
                    jg4Var.d0 = false;
                    jg4Var.d();
                    jg4Var.h0.run();
                    break;
                }
                break;
            case 1:
                jg4 jg4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                jg4Var2.n = i7;
                jg4Var2.r = i8;
                break;
            default:
                jg4 jg4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                pn0 pn0Var = jg4Var3.M;
                pn0Var.l = i9;
                pn0Var.m = i10;
                break;
        }
    }
}
