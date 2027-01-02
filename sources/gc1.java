// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gc1 extends b37 {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ KeyEvent.Callback d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc1(KeyEvent.Callback callback, Context context, long j, e eVar, ave aveVar, byte b) {
        super(context, j, 0L, eVar, aveVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override // b37
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                kc1 kc1Var = (kc1) this.d0;
                Paint paint = kc1Var.e;
                RectF rectF = kc1Var.C0;
                rectF.set(rect);
                boolean g = kc1Var.g();
                on0 on0Var = kc1Var.a0;
                if (!g) {
                    Paint c = on0Var.c(1.0f);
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
                    kc1Var.h(on0Var, canvas, kc1Var.C0, f, false, -kc1Var.Q.getX(), -kc1Var.Q.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // b37
    public final boolean h() {
        switch (this.c0) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // b37
    public final void i() {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f12) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }

    @Override // b37
    public final void n(boolean z) {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f12) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }
}
