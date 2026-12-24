// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rw8 extends View {
    public final /* synthetic */ sw8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw8(sw8 sw8Var, Context context) {
        super(context);
        this.a = sw8Var;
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
        sw8 sw8Var = this.a;
        fv8 fv8Var = sw8Var.w;
        ImageReceiver imageReceiver2 = sw8Var.c;
        ImageReceiver imageReceiver3 = sw8Var.d;
        if (sw8Var.s) {
            imageReceiver2.b0(gu5.b(sw8Var.r), null, os3.f(sw8Var.r, p0c.U6, 0.5f, null), "webp", null, 1);
            if (fc7.g4(sw8Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.Z(gu5.d(fc7.J1(sw8Var.r), sw8Var.r), "140_140", null, null, "tgs", null, 1);
                if (!sw8Var.e) {
                    if (sw8Var.h == 0.0f) {
                        sw8Var.h = 1.0f;
                        if (imageReceiver.x() != null) {
                            imageReceiver.x().J(0, false, false);
                        }
                    }
                    if (imageReceiver.x() != null) {
                        imageReceiver.x().start();
                    }
                    if (imageReceiver.x() != null && imageReceiver.x().w() && fv8Var.v3) {
                        bm.r(fv8Var.m3);
                        bm.h3(fv8Var.m3, 0L);
                    }
                } else if (imageReceiver.x() != null) {
                    imageReceiver.x().stop();
                }
                if (sw8Var.f) {
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().stop();
                    }
                } else if (imageReceiver2.x() != null) {
                    imageReceiver2.x().start();
                }
                z = sw8Var.f;
                float f = sw8Var.n;
                if (z) {
                    if (f != 0.0f) {
                        sw8Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    sw8Var.n = f + 0.10666667f;
                    invalidate();
                }
                sw8Var.n = Utilities.i(sw8Var.n, 1.0f, 0.0f);
                z2 = sw8Var.e;
                float f2 = sw8Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        sw8Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    sw8Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                sw8Var.h = Utilities.i(sw8Var.h, 1.0f, 0.0f);
                float f3 = fv8Var.s3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.g0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((sw8Var.n * 0.7f) + 0.3f);
                imageReceiver2.g(canvas);
                if (sw8Var.h == 0.0f) {
                    imageReceiver.g0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(sw8Var.h);
                    imageReceiver.g(canvas);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!sw8Var.e) {
        }
        if (sw8Var.f) {
        }
        z = sw8Var.f;
        float f6 = sw8Var.n;
        if (z) {
        }
        sw8Var.n = Utilities.i(sw8Var.n, 1.0f, 0.0f);
        z2 = sw8Var.e;
        float f22 = sw8Var.h;
        if (z2) {
        }
        sw8Var.h = Utilities.i(sw8Var.h, 1.0f, 0.0f);
        float f32 = fv8Var.s3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.g0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((sw8Var.n * 0.7f) + 0.3f);
        imageReceiver2.g(canvas);
        if (sw8Var.h == 0.0f) {
        }
    }
}
