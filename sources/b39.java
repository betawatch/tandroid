// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b39 extends View {
    public final /* synthetic */ c39 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b39(c39 c39Var, Context context) {
        super(context);
        this.a = c39Var;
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
        c39 c39Var = this.a;
        q19 q19Var = c39Var.w;
        ImageReceiver imageReceiver2 = c39Var.c;
        ImageReceiver imageReceiver3 = c39Var.d;
        if (c39Var.s) {
            imageReceiver2.c0(oz5.b(c39Var.r), null, bw3.f(c39Var.r, ord.U6, 0.5f, null), "webp", null, 1);
            if (vh7.i4(c39Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.a0(oz5.d(vh7.J1(c39Var.r), c39Var.r), "140_140", null, null, "tgs", null, 1);
                if (!c39Var.e) {
                    if (c39Var.h == 0.0f) {
                        c39Var.h = 1.0f;
                        if (imageReceiver.x() != null) {
                            imageReceiver.x().J(0, false, false);
                        }
                    }
                    if (imageReceiver.x() != null) {
                        imageReceiver.x().start();
                    }
                    if (imageReceiver.x() != null && imageReceiver.x().w() && q19Var.y3) {
                        an.r(q19Var.p3);
                        an.i3(q19Var.p3, 0L);
                    }
                } else if (imageReceiver.x() != null) {
                    imageReceiver.x().stop();
                }
                if (c39Var.f) {
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().stop();
                    }
                } else if (imageReceiver2.x() != null) {
                    imageReceiver2.x().start();
                }
                z = c39Var.f;
                float f = c39Var.n;
                if (z) {
                    if (f != 0.0f) {
                        c39Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    c39Var.n = f + 0.10666667f;
                    invalidate();
                }
                c39Var.n = Utilities.i(c39Var.n, 1.0f, 0.0f);
                z2 = c39Var.e;
                float f2 = c39Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        c39Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    c39Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                c39Var.h = Utilities.i(c39Var.h, 1.0f, 0.0f);
                float f3 = q19Var.v3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.h0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((c39Var.n * 0.7f) + 0.3f);
                imageReceiver2.g(canvas);
                if (c39Var.h == 0.0f) {
                    imageReceiver.h0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(c39Var.h);
                    imageReceiver.g(canvas);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!c39Var.e) {
        }
        if (c39Var.f) {
        }
        z = c39Var.f;
        float f6 = c39Var.n;
        if (z) {
        }
        c39Var.n = Utilities.i(c39Var.n, 1.0f, 0.0f);
        z2 = c39Var.e;
        float f22 = c39Var.h;
        if (z2) {
        }
        c39Var.h = Utilities.i(c39Var.h, 1.0f, 0.0f);
        float f32 = q19Var.v3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.h0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((c39Var.n * 0.7f) + 0.3f);
        imageReceiver2.g(canvas);
        if (c39Var.h == 0.0f) {
        }
    }
}
