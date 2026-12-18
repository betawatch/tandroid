// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qd1 extends zd7 {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ KeyEvent.Callback d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qd1(KeyEvent.Callback callback, Context context, long j, e eVar, f6c f6cVar, byte b) {
        super(context, j, 0L, eVar, f6cVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override // zd7
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                ud1 ud1Var = (ud1) this.d0;
                Paint paint = ud1Var.e;
                RectF rectF = ud1Var.C0;
                rectF.set(rect);
                boolean g = ud1Var.g();
                xn0 xn0Var = ud1Var.a0;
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
                    ud1Var.h(xn0Var, canvas, ud1Var.C0, f, false, -ud1Var.Q.getX(), -ud1Var.Q.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // zd7
    public final boolean h() {
        switch (this.c0) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // zd7
    public final void i() {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((d42) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }

    @Override // zd7
    public final void n(boolean z) {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((d42) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }
}
