// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b29 extends View {
    public final /* synthetic */ c29 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b29(c29 c29Var, Context context) {
        super(context);
        this.a = c29Var;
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
        c29 c29Var = this.a;
        q09 q09Var = c29Var.w;
        ImageReceiver imageReceiver2 = c29Var.c;
        ImageReceiver imageReceiver3 = c29Var.d;
        if (c29Var.s) {
            imageReceiver2.c0(mz5.b(c29Var.r), null, aw3.f(c29Var.r, fqd.U6, 0.5f, null), "webp", null, 1);
            if (hh7.i4(c29Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.a0(mz5.d(hh7.J1(c29Var.r), c29Var.r), "140_140", null, null, "tgs", null, 1);
                if (!c29Var.e) {
                    if (c29Var.h == 0.0f) {
                        c29Var.h = 1.0f;
                        if (imageReceiver.x() != null) {
                            imageReceiver.x().J(0, false, false);
                        }
                    }
                    if (imageReceiver.x() != null) {
                        imageReceiver.x().start();
                    }
                    if (imageReceiver.x() != null && imageReceiver.x().w() && q09Var.y3) {
                        an.r(q09Var.p3);
                        an.i3(q09Var.p3, 0L);
                    }
                } else if (imageReceiver.x() != null) {
                    imageReceiver.x().stop();
                }
                if (c29Var.f) {
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().stop();
                    }
                } else if (imageReceiver2.x() != null) {
                    imageReceiver2.x().start();
                }
                z = c29Var.f;
                float f = c29Var.n;
                if (z) {
                    if (f != 0.0f) {
                        c29Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    c29Var.n = f + 0.10666667f;
                    invalidate();
                }
                c29Var.n = Utilities.i(c29Var.n, 1.0f, 0.0f);
                z2 = c29Var.e;
                float f2 = c29Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        c29Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    c29Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                c29Var.h = Utilities.i(c29Var.h, 1.0f, 0.0f);
                float f3 = q09Var.v3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.h0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((c29Var.n * 0.7f) + 0.3f);
                imageReceiver2.g(canvas);
                if (c29Var.h == 0.0f) {
                    imageReceiver.h0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(c29Var.h);
                    imageReceiver.g(canvas);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!c29Var.e) {
        }
        if (c29Var.f) {
        }
        z = c29Var.f;
        float f6 = c29Var.n;
        if (z) {
        }
        c29Var.n = Utilities.i(c29Var.n, 1.0f, 0.0f);
        z2 = c29Var.e;
        float f22 = c29Var.h;
        if (z2) {
        }
        c29Var.h = Utilities.i(c29Var.h, 1.0f, 0.0f);
        float f32 = q09Var.v3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.h0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((c29Var.n * 0.7f) + 0.3f);
        imageReceiver2.g(canvas);
        if (c29Var.h == 0.0f) {
        }
    }
}
