// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f39 extends View {
    public final /* synthetic */ g39 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f39(g39 g39Var, Context context) {
        super(context);
        this.a = g39Var;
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
        g39 g39Var = this.a;
        t19 t19Var = g39Var.w;
        ImageReceiver imageReceiver2 = g39Var.c;
        ImageReceiver imageReceiver3 = g39Var.d;
        if (g39Var.s) {
            imageReceiver2.c0(xz5.b(g39Var.r), null, hw3.f(g39Var.r, l8c.U6, 0.5f, null), "webp", null, 1);
            if (fi7.i4(g39Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.a0(xz5.d(fi7.J1(g39Var.r), g39Var.r), "140_140", null, null, "tgs", null, 1);
                if (!g39Var.e) {
                    if (g39Var.h == 0.0f) {
                        g39Var.h = 1.0f;
                        if (imageReceiver.x() != null) {
                            imageReceiver.x().J(0, false, false);
                        }
                    }
                    if (imageReceiver.x() != null) {
                        imageReceiver.x().start();
                    }
                    if (imageReceiver.x() != null && imageReceiver.x().w() && t19Var.y3) {
                        cn.r(t19Var.p3);
                        cn.h3(t19Var.p3, 0L);
                    }
                } else if (imageReceiver.x() != null) {
                    imageReceiver.x().stop();
                }
                if (g39Var.f) {
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().stop();
                    }
                } else if (imageReceiver2.x() != null) {
                    imageReceiver2.x().start();
                }
                z = g39Var.f;
                float f = g39Var.n;
                if (z) {
                    if (f != 0.0f) {
                        g39Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    g39Var.n = f + 0.10666667f;
                    invalidate();
                }
                g39Var.n = Utilities.i(g39Var.n, 1.0f, 0.0f);
                z2 = g39Var.e;
                float f2 = g39Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        g39Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    g39Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                g39Var.h = Utilities.i(g39Var.h, 1.0f, 0.0f);
                float f3 = t19Var.v3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.h0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((g39Var.n * 0.7f) + 0.3f);
                imageReceiver2.g(canvas);
                if (g39Var.h == 0.0f) {
                    imageReceiver.h0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(g39Var.h);
                    imageReceiver.g(canvas);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!g39Var.e) {
        }
        if (g39Var.f) {
        }
        z = g39Var.f;
        float f6 = g39Var.n;
        if (z) {
        }
        g39Var.n = Utilities.i(g39Var.n, 1.0f, 0.0f);
        z2 = g39Var.e;
        float f22 = g39Var.h;
        if (z2) {
        }
        g39Var.h = Utilities.i(g39Var.h, 1.0f, 0.0f);
        float f32 = t19Var.v3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.h0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((g39Var.n * 0.7f) + 0.3f);
        imageReceiver2.g(canvas);
        if (g39Var.h == 0.0f) {
        }
    }
}
