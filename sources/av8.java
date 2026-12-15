// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class av8 extends View {
    public final /* synthetic */ bv8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av8(bv8 bv8Var, Context context) {
        super(context);
        this.a = bv8Var;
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
        bv8 bv8Var = this.a;
        ot8 ot8Var = bv8Var.w;
        ImageReceiver imageReceiver2 = bv8Var.c;
        ImageReceiver imageReceiver3 = bv8Var.d;
        if (bv8Var.s) {
            imageReceiver2.d0(vt5.b(bv8Var.r), null, ls3.f(bv8Var.r, gyb.U6, 0.5f, null), "webp", null, 1);
            if (db7.Y3(bv8Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.b0(vt5.d(db7.G1(bv8Var.r), bv8Var.r), "140_140", null, null, "tgs", null, 1);
                if (!bv8Var.e) {
                    if (bv8Var.h == 0.0f) {
                        bv8Var.h = 1.0f;
                        if (imageReceiver.y() != null) {
                            imageReceiver.y().J(0, false, false);
                        }
                    }
                    if (imageReceiver.y() != null) {
                        imageReceiver.y().start();
                    }
                    if (imageReceiver.y() != null && imageReceiver.y().w() && ot8Var.w3) {
                        bm.r(ot8Var.n3);
                        bm.g3(ot8Var.n3, 0L);
                    }
                } else if (imageReceiver.y() != null) {
                    imageReceiver.y().stop();
                }
                if (bv8Var.f) {
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().stop();
                    }
                } else if (imageReceiver2.y() != null) {
                    imageReceiver2.y().start();
                }
                z = bv8Var.f;
                float f = bv8Var.n;
                if (z) {
                    if (f != 0.0f) {
                        bv8Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    bv8Var.n = f + 0.10666667f;
                    invalidate();
                }
                bv8Var.n = Utilities.i(bv8Var.n, 1.0f, 0.0f);
                z2 = bv8Var.e;
                float f2 = bv8Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        bv8Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    bv8Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                bv8Var.h = Utilities.i(bv8Var.h, 1.0f, 0.0f);
                float f3 = ot8Var.t3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.i0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((bv8Var.n * 0.7f) + 0.3f);
                imageReceiver2.h(canvas, null);
                if (bv8Var.h == 0.0f) {
                    imageReceiver.i0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(bv8Var.h);
                    imageReceiver.h(canvas, null);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!bv8Var.e) {
        }
        if (bv8Var.f) {
        }
        z = bv8Var.f;
        float f6 = bv8Var.n;
        if (z) {
        }
        bv8Var.n = Utilities.i(bv8Var.n, 1.0f, 0.0f);
        z2 = bv8Var.e;
        float f22 = bv8Var.h;
        if (z2) {
        }
        bv8Var.h = Utilities.i(bv8Var.h, 1.0f, 0.0f);
        float f32 = ot8Var.t3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.i0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((bv8Var.n * 0.7f) + 0.3f);
        imageReceiver2.h(canvas, null);
        if (bv8Var.h == 0.0f) {
        }
    }
}
