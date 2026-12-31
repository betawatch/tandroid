// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mc1 extends l57 {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ KeyEvent.Callback d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc1(KeyEvent.Callback callback, Context context, long j, e eVar, wue wueVar, byte b) {
        super(context, j, 0L, eVar, wueVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override // l57
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                qc1 qc1Var = (qc1) this.d0;
                Paint paint = qc1Var.e;
                RectF rectF = qc1Var.C0;
                rectF.set(rect);
                boolean g = qc1Var.g();
                rn0 rn0Var = qc1Var.a0;
                if (!g) {
                    Paint c = rn0Var.c(1.0f);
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
                    qc1Var.h(rn0Var, canvas, qc1Var.C0, f, false, -qc1Var.Q.getX(), -qc1Var.Q.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // l57
    public final boolean h() {
        switch (this.c0) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // l57
    public final void i() {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s12) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }

    @Override // l57
    public final void n(boolean z) {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s12) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }
}
