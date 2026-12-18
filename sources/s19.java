// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s19 extends View {
    public final /* synthetic */ t19 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s19(t19 t19Var, Context context) {
        super(context);
        this.a = t19Var;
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
        t19 t19Var = this.a;
        g09 g09Var = t19Var.w;
        ImageReceiver imageReceiver2 = t19Var.c;
        ImageReceiver imageReceiver3 = t19Var.d;
        if (t19Var.s) {
            imageReceiver2.c0(qy5.b(t19Var.r), null, av3.f(t19Var.r, j6c.U6, 0.5f, null), "webp", null, 1);
            if (ug7.b4(t19Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.a0(qy5.d(ug7.G1(t19Var.r), t19Var.r), "140_140", null, null, "tgs", null, 1);
                if (!t19Var.e) {
                    if (t19Var.h == 0.0f) {
                        t19Var.h = 1.0f;
                        if (imageReceiver.x() != null) {
                            imageReceiver.x().J(0, false, false);
                        }
                    }
                    if (imageReceiver.x() != null) {
                        imageReceiver.x().start();
                    }
                    if (imageReceiver.x() != null && imageReceiver.x().w() && g09Var.z3) {
                        cm.r(g09Var.q3);
                        cm.g3(g09Var.q3, 0L);
                    }
                } else if (imageReceiver.x() != null) {
                    imageReceiver.x().stop();
                }
                if (t19Var.f) {
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().stop();
                    }
                } else if (imageReceiver2.x() != null) {
                    imageReceiver2.x().start();
                }
                z = t19Var.f;
                float f = t19Var.n;
                if (z) {
                    if (f != 0.0f) {
                        t19Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    t19Var.n = f + 0.10666667f;
                    invalidate();
                }
                t19Var.n = Utilities.i(t19Var.n, 1.0f, 0.0f);
                z2 = t19Var.e;
                float f2 = t19Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        t19Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    t19Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                t19Var.h = Utilities.i(t19Var.h, 1.0f, 0.0f);
                float f3 = g09Var.w3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.h0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((t19Var.n * 0.7f) + 0.3f);
                imageReceiver2.g(canvas);
                if (t19Var.h == 0.0f) {
                    imageReceiver.h0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(t19Var.h);
                    imageReceiver.g(canvas);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!t19Var.e) {
        }
        if (t19Var.f) {
        }
        z = t19Var.f;
        float f6 = t19Var.n;
        if (z) {
        }
        t19Var.n = Utilities.i(t19Var.n, 1.0f, 0.0f);
        z2 = t19Var.e;
        float f22 = t19Var.h;
        if (z2) {
        }
        t19Var.h = Utilities.i(t19Var.h, 1.0f, 0.0f);
        float f32 = g09Var.w3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.h0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((t19Var.n * 0.7f) + 0.3f);
        imageReceiver2.g(canvas);
        if (t19Var.h == 0.0f) {
        }
    }
}
