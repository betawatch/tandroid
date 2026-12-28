// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ad1 extends f87 {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ KeyEvent.Callback d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ad1(KeyEvent.Callback callback, Context context, long j, e eVar, wie wieVar, byte b) {
        super(context, j, 0L, eVar, wieVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override // f87
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                ed1 ed1Var = (ed1) this.d0;
                Paint paint = ed1Var.e;
                RectF rectF = ed1Var.C0;
                rectF.set(rect);
                boolean g = ed1Var.g();
                xn0 xn0Var = ed1Var.a0;
                if (!g) {
                    Paint c = xn0Var.c(1.0f);
                    if (c != null) {
                        canvas.drawRoundRect(rectF, f, f, c);
                        paint.setAlpha(80);
                        canvas.drawRoundRect(rectF, f, f, paint);
                        break;
                    } else {
                        paint.setAlpha(128);
                        canvas.drawRoundRect(rectF, f, f, paint);
                        break;
                    }
                } else {
                    ed1Var.h(xn0Var, canvas, ed1Var.C0, f, false, -ed1Var.Q.getX(), -ed1Var.Q.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // f87
    public final boolean h() {
        switch (this.c0) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // f87
    public final void i() {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((v22) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }

    @Override // f87
    public final void n(boolean z) {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((v22) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }
}
