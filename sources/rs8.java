// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rs8 extends View {
    public final /* synthetic */ ss8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs8(ss8 ss8Var, Context context) {
        super(context);
        this.a = ss8Var;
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
        ss8 ss8Var = this.a;
        gr8 gr8Var = ss8Var.w;
        ImageReceiver imageReceiver2 = ss8Var.c;
        ImageReceiver imageReceiver3 = ss8Var.d;
        if (ss8Var.s) {
            imageReceiver2.d0(lr5.b(ss8Var.r), null, nr3.f(ss8Var.r, lvb.a7, 0.5f, null), "webp", null, 1);
            if (e97.X3(ss8Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.b0(lr5.d(e97.G1(ss8Var.r), ss8Var.r), "140_140", null, null, "tgs", null, 1);
                if (!ss8Var.e) {
                    if (ss8Var.h == 0.0f) {
                        ss8Var.h = 1.0f;
                        if (imageReceiver.y() != null) {
                            imageReceiver.y().J(0, false, false);
                        }
                    }
                    if (imageReceiver.y() != null) {
                        imageReceiver.y().start();
                    }
                    if (imageReceiver.y() != null && imageReceiver.y().w() && gr8Var.v3) {
                        pl.r(gr8Var.m3);
                        pl.f3(gr8Var.m3, 0L);
                    }
                } else if (imageReceiver.y() != null) {
                    imageReceiver.y().stop();
                }
                if (ss8Var.f) {
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().stop();
                    }
                } else if (imageReceiver2.y() != null) {
                    imageReceiver2.y().start();
                }
                z = ss8Var.f;
                float f = ss8Var.n;
                if (z) {
                    if (f != 0.0f) {
                        ss8Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    ss8Var.n = f + 0.10666667f;
                    invalidate();
                }
                ss8Var.n = Utilities.i(ss8Var.n, 1.0f, 0.0f);
                z2 = ss8Var.e;
                float f2 = ss8Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        ss8Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    ss8Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                ss8Var.h = Utilities.i(ss8Var.h, 1.0f, 0.0f);
                float f3 = gr8Var.s3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.i0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((ss8Var.n * 0.7f) + 0.3f);
                imageReceiver2.h(canvas, null);
                if (ss8Var.h == 0.0f) {
                    imageReceiver.i0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(ss8Var.h);
                    imageReceiver.h(canvas, null);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!ss8Var.e) {
        }
        if (ss8Var.f) {
        }
        z = ss8Var.f;
        float f6 = ss8Var.n;
        if (z) {
        }
        ss8Var.n = Utilities.i(ss8Var.n, 1.0f, 0.0f);
        z2 = ss8Var.e;
        float f22 = ss8Var.h;
        if (z2) {
        }
        ss8Var.h = Utilities.i(ss8Var.h, 1.0f, 0.0f);
        float f32 = gr8Var.s3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.i0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((ss8Var.n * 0.7f) + 0.3f);
        imageReceiver2.h(canvas, null);
        if (ss8Var.h == 0.0f) {
        }
    }
}
