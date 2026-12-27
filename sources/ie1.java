// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ie1 extends pe7 {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ KeyEvent.Callback d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ie1(KeyEvent.Callback callback, Context context, long j, e eVar, bqd bqdVar, byte b) {
        super(context, j, 0L, eVar, bqdVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override // pe7
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                me1 me1Var = (me1) this.d0;
                Paint paint = me1Var.e;
                RectF rectF = me1Var.C0;
                rectF.set(rect);
                boolean g = me1Var.g();
                to0 to0Var = me1Var.a0;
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
                    me1Var.h(to0Var, canvas, me1Var.C0, f, false, -me1Var.Q.getX(), -me1Var.Q.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // pe7
    public final boolean h() {
        switch (this.c0) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // pe7
    public final void i() {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s42) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }

    @Override // pe7
    public final void n(boolean z) {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s42) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }
}
