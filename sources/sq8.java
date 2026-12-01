// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sq8 extends View {
    public final /* synthetic */ tq8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq8(tq8 tq8Var, Context context) {
        super(context);
        this.a = tq8Var;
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
        tq8 tq8Var = this.a;
        hp8 hp8Var = tq8Var.w;
        ImageReceiver imageReceiver2 = tq8Var.c;
        ImageReceiver imageReceiver3 = tq8Var.d;
        if (tq8Var.s) {
            imageReceiver2.d0(jq5.b(tq8Var.r), null, sq3.f(tq8Var.r, ctb.a7, 0.5f, null), "webp", null, 1);
            if (a87.W3(tq8Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.b0(jq5.d(a87.F1(tq8Var.r), tq8Var.r), "140_140", null, null, "tgs", null, 1);
                if (!tq8Var.e) {
                    if (tq8Var.h == 0.0f) {
                        tq8Var.h = 1.0f;
                        if (imageReceiver.y() != null) {
                            imageReceiver.y().I(0, false, false);
                        }
                    }
                    if (imageReceiver.y() != null) {
                        imageReceiver.y().start();
                    }
                    if (imageReceiver.y() != null && imageReceiver.y().v() && hp8Var.v3) {
                        gl.r(hp8Var.m3);
                        gl.e3(hp8Var.m3, 0L);
                    }
                } else if (imageReceiver.y() != null) {
                    imageReceiver.y().stop();
                }
                if (tq8Var.f) {
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().stop();
                    }
                } else if (imageReceiver2.y() != null) {
                    imageReceiver2.y().start();
                }
                z = tq8Var.f;
                float f = tq8Var.n;
                if (z) {
                    if (f != 0.0f) {
                        tq8Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    tq8Var.n = f + 0.10666667f;
                    invalidate();
                }
                tq8Var.n = Utilities.i(tq8Var.n, 1.0f, 0.0f);
                z2 = tq8Var.e;
                float f2 = tq8Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        tq8Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    tq8Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                tq8Var.h = Utilities.i(tq8Var.h, 1.0f, 0.0f);
                float f3 = hp8Var.s3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.i0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((tq8Var.n * 0.7f) + 0.3f);
                imageReceiver2.h(canvas, null);
                if (tq8Var.h == 0.0f) {
                    imageReceiver.i0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(tq8Var.h);
                    imageReceiver.h(canvas, null);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!tq8Var.e) {
        }
        if (tq8Var.f) {
        }
        z = tq8Var.f;
        float f6 = tq8Var.n;
        if (z) {
        }
        tq8Var.n = Utilities.i(tq8Var.n, 1.0f, 0.0f);
        z2 = tq8Var.e;
        float f22 = tq8Var.h;
        if (z2) {
        }
        tq8Var.h = Utilities.i(tq8Var.h, 1.0f, 0.0f);
        float f32 = hp8Var.s3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.i0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((tq8Var.n * 0.7f) + 0.3f);
        imageReceiver2.h(canvas, null);
        if (tq8Var.h == 0.0f) {
        }
    }
}
