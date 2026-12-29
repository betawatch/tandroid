// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hw8 extends View {
    public final /* synthetic */ iw8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw8(iw8 iw8Var, Context context) {
        super(context);
        this.a = iw8Var;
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
        iw8 iw8Var = this.a;
        xu8 xu8Var = iw8Var.w;
        ImageReceiver imageReceiver2 = iw8Var.c;
        ImageReceiver imageReceiver3 = iw8Var.d;
        if (iw8Var.s) {
            imageReceiver2.b0(au5.b(iw8Var.r), null, bt3.f(iw8Var.r, yle.U6, 0.5f, null), "webp", null, 1);
            if (dc7.k4(iw8Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.Z(au5.d(dc7.K1(iw8Var.r), iw8Var.r), "140_140", null, null, "tgs", null, 1);
                if (!iw8Var.e) {
                    if (iw8Var.h == 0.0f) {
                        iw8Var.h = 1.0f;
                        if (imageReceiver.x() != null) {
                            imageReceiver.x().J(0, false, false);
                        }
                    }
                    if (imageReceiver.x() != null) {
                        imageReceiver.x().start();
                    }
                    if (imageReceiver.x() != null && imageReceiver.x().w() && xu8Var.y3) {
                        nm.r(xu8Var.p3);
                        nm.i3(xu8Var.p3, 0L);
                    }
                } else if (imageReceiver.x() != null) {
                    imageReceiver.x().stop();
                }
                if (iw8Var.f) {
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().stop();
                    }
                } else if (imageReceiver2.x() != null) {
                    imageReceiver2.x().start();
                }
                z = iw8Var.f;
                float f = iw8Var.n;
                if (z) {
                    if (f != 0.0f) {
                        iw8Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    iw8Var.n = f + 0.10666667f;
                    invalidate();
                }
                iw8Var.n = Utilities.i(iw8Var.n, 1.0f, 0.0f);
                z2 = iw8Var.e;
                float f2 = iw8Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        iw8Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    iw8Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                iw8Var.h = Utilities.i(iw8Var.h, 1.0f, 0.0f);
                float f3 = xu8Var.v3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.g0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((iw8Var.n * 0.7f) + 0.3f);
                imageReceiver2.g(canvas);
                if (iw8Var.h == 0.0f) {
                    imageReceiver.g0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(iw8Var.h);
                    imageReceiver.g(canvas);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!iw8Var.e) {
        }
        if (iw8Var.f) {
        }
        z = iw8Var.f;
        float f6 = iw8Var.n;
        if (z) {
        }
        iw8Var.n = Utilities.i(iw8Var.n, 1.0f, 0.0f);
        z2 = iw8Var.e;
        float f22 = iw8Var.h;
        if (z2) {
        }
        iw8Var.h = Utilities.i(iw8Var.h, 1.0f, 0.0f);
        float f32 = xu8Var.v3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.g0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((iw8Var.n * 0.7f) + 0.3f);
        imageReceiver2.g(canvas);
        if (iw8Var.h == 0.0f) {
        }
    }
}
