// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ir8 extends View {
    public final /* synthetic */ jr8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir8(jr8 jr8Var, Context context) {
        super(context);
        this.a = jr8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0051  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        boolean z;
        boolean z2;
        super.draw(canvas);
        jr8 jr8Var = this.a;
        aq8 aq8Var = jr8Var.w;
        ImageReceiver imageReceiver2 = jr8Var.c;
        ImageReceiver imageReceiver3 = jr8Var.d;
        if (jr8Var.s) {
            imageReceiver2.b0(tq5.c(jr8Var.r), null, lr3.f(jr8Var.r, ave.U6, 0.5f, null), "webp", null, 1);
            if (z77.k4(jr8Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.Z(tq5.b(z77.K1(jr8Var.r), jr8Var.r), "140_140", null, null, "tgs", null, 1);
                if (!jr8Var.e) {
                    if (jr8Var.h == 0.0f) {
                        jr8Var.h = 1.0f;
                        if (imageReceiver.x() != null) {
                            imageReceiver.x().J(0, false, false);
                        }
                    }
                    if (imageReceiver.x() != null) {
                        imageReceiver.x().start();
                    }
                    if (imageReceiver.x() != null && imageReceiver.x().w() && aq8Var.y3) {
                        pm.r(aq8Var.p3);
                        pm.i3(aq8Var.p3, 0L);
                    }
                } else if (imageReceiver.x() != null) {
                    imageReceiver.x().stop();
                }
                if (jr8Var.f) {
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().stop();
                    }
                } else if (imageReceiver2.x() != null) {
                    imageReceiver2.x().start();
                }
                z = jr8Var.f;
                float f = jr8Var.n;
                if (z) {
                    if (f != 0.0f) {
                        jr8Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    jr8Var.n = f + 0.10666667f;
                    invalidate();
                }
                jr8Var.n = Utilities.i(jr8Var.n, 1.0f, 0.0f);
                z2 = jr8Var.e;
                float f2 = jr8Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        jr8Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    jr8Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                jr8Var.h = Utilities.i(jr8Var.h, 1.0f, 0.0f);
                float f3 = aq8Var.v3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.g0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((jr8Var.n * 0.7f) + 0.3f);
                imageReceiver2.g(canvas);
                if (jr8Var.h == 0.0f) {
                    imageReceiver.g0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(jr8Var.h);
                    imageReceiver.g(canvas);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!jr8Var.e) {
        }
        if (jr8Var.f) {
        }
        z = jr8Var.f;
        float f6 = jr8Var.n;
        if (z) {
        }
        jr8Var.n = Utilities.i(jr8Var.n, 1.0f, 0.0f);
        z2 = jr8Var.e;
        float f22 = jr8Var.h;
        if (z2) {
        }
        jr8Var.h = Utilities.i(jr8Var.h, 1.0f, 0.0f);
        float f32 = aq8Var.v3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.g0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((jr8Var.n * 0.7f) + 0.3f);
        imageReceiver2.g(canvas);
        if (jr8Var.h == 0.0f) {
        }
    }
}
