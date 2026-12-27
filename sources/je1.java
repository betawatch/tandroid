// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class je1 extends df7 {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ KeyEvent.Callback d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ je1(KeyEvent.Callback callback, Context context, long j, e eVar, krd krdVar, byte b) {
        super(context, j, 0L, eVar, krdVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override // df7
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                ne1 ne1Var = (ne1) this.d0;
                Paint paint = ne1Var.e;
                RectF rectF = ne1Var.C0;
                rectF.set(rect);
                boolean g = ne1Var.g();
                to0 to0Var = ne1Var.a0;
                if (!g) {
                    Paint c = to0Var.c(1.0f);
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
                    ne1Var.h(to0Var, canvas, ne1Var.C0, f, false, -ne1Var.Q.getX(), -ne1Var.Q.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // df7
    public final boolean h() {
        switch (this.c0) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // df7
    public final void i() {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((t42) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }

    @Override // df7
    public final void n(boolean z) {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((t42) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }
}
