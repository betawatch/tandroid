// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mc1 extends a67 {
    public final /* synthetic */ byte W;
    public final /* synthetic */ KeyEvent.Callback a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc1(KeyEvent.Callback callback, Context context, long j, e eVar, stb stbVar, byte b) {
        super(context, j, 0L, eVar, stbVar);
        this.W = b;
        this.a0 = callback;
    }

    @Override // a67
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.W) {
            case 0:
                qc1 qc1Var = (qc1) this.a0;
                Paint paint = qc1Var.e;
                RectF rectF = qc1Var.z0;
                rectF.set(rect);
                boolean g = qc1Var.g();
                vm0 vm0Var = qc1Var.U;
                if (!g) {
                    Paint c = vm0Var.c(1.0f);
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
                    qc1Var.h(vm0Var, canvas, qc1Var.z0, f, false, -qc1Var.N.getX(), -qc1Var.N.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // a67
    public final boolean h() {
        switch (this.W) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // a67
    public final void i() {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((x22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                    break;
                }
                break;
        }
    }

    @Override // a67
    public final void n(boolean z) {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((x22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                    break;
                }
                break;
        }
    }
}
