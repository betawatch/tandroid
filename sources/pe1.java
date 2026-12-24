// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pe1 extends mf7 {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ KeyEvent.Callback d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pe1(KeyEvent.Callback callback, Context context, long j, e eVar, h8c h8cVar, byte b) {
        super(context, j, 0L, eVar, h8cVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override // mf7
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                te1 te1Var = (te1) this.d0;
                Paint paint = te1Var.e;
                RectF rectF = te1Var.C0;
                rectF.set(rect);
                boolean g = te1Var.g();
                xo0 xo0Var = te1Var.a0;
                if (!g) {
                    Paint c = xo0Var.c(1.0f);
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
                    te1Var.h(xo0Var, canvas, te1Var.C0, f, false, -te1Var.Q.getX(), -te1Var.Q.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // mf7
    public final boolean h() {
        switch (this.c0) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // mf7
    public final void i() {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((a52) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }

    @Override // mf7
    public final void n(boolean z) {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((a52) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }
}
