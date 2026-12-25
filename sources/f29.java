// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f29 extends View {
    public final /* synthetic */ g29 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f29(g29 g29Var, Context context) {
        super(context);
        this.a = g29Var;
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
        g29 g29Var = this.a;
        u09 u09Var = g29Var.w;
        ImageReceiver imageReceiver2 = g29Var.c;
        ImageReceiver imageReceiver3 = g29Var.d;
        if (g29Var.s) {
            imageReceiver2.c0(tz5.b(g29Var.r), null, fw3.f(g29Var.r, d7c.U6, 0.5f, null), "webp", null, 1);
            if (qh7.i4(g29Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.a0(tz5.d(qh7.J1(g29Var.r), g29Var.r), "140_140", null, null, "tgs", null, 1);
                if (!g29Var.e) {
                    if (g29Var.h == 0.0f) {
                        g29Var.h = 1.0f;
                        if (imageReceiver.x() != null) {
                            imageReceiver.x().J(0, false, false);
                        }
                    }
                    if (imageReceiver.x() != null) {
                        imageReceiver.x().start();
                    }
                    if (imageReceiver.x() != null && imageReceiver.x().w() && u09Var.y3) {
                        cn.r(u09Var.p3);
                        cn.h3(u09Var.p3, 0L);
                    }
                } else if (imageReceiver.x() != null) {
                    imageReceiver.x().stop();
                }
                if (g29Var.f) {
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().stop();
                    }
                } else if (imageReceiver2.x() != null) {
                    imageReceiver2.x().start();
                }
                z = g29Var.f;
                float f = g29Var.n;
                if (z) {
                    if (f != 0.0f) {
                        g29Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    g29Var.n = f + 0.10666667f;
                    invalidate();
                }
                g29Var.n = Utilities.i(g29Var.n, 1.0f, 0.0f);
                z2 = g29Var.e;
                float f2 = g29Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        g29Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    g29Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                g29Var.h = Utilities.i(g29Var.h, 1.0f, 0.0f);
                float f3 = u09Var.v3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.h0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((g29Var.n * 0.7f) + 0.3f);
                imageReceiver2.g(canvas);
                if (g29Var.h == 0.0f) {
                    imageReceiver.h0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(g29Var.h);
                    imageReceiver.g(canvas);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!g29Var.e) {
        }
        if (g29Var.f) {
        }
        z = g29Var.f;
        float f6 = g29Var.n;
        if (z) {
        }
        g29Var.n = Utilities.i(g29Var.n, 1.0f, 0.0f);
        z2 = g29Var.e;
        float f22 = g29Var.h;
        if (z2) {
        }
        g29Var.h = Utilities.i(g29Var.h, 1.0f, 0.0f);
        float f32 = u09Var.v3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.h0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((g29Var.n * 0.7f) + 0.3f);
        imageReceiver2.g(canvas);
        if (g29Var.h == 0.0f) {
        }
    }
}
