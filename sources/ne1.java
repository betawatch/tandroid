// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ne1 extends xe7 {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ KeyEvent.Callback d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ne1(KeyEvent.Callback callback, Context context, long j, e eVar, z6c z6cVar, byte b) {
        super(context, j, 0L, eVar, z6cVar);
        this.c0 = b;
        this.d0 = callback;
    }

    @Override // xe7
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.c0) {
            case 0:
                re1 re1Var = (re1) this.d0;
                Paint paint = re1Var.e;
                RectF rectF = re1Var.C0;
                rectF.set(rect);
                boolean g = re1Var.g();
                wo0 wo0Var = re1Var.a0;
                if (!g) {
                    Paint c = wo0Var.c(1.0f);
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
                    re1Var.h(wo0Var, canvas, re1Var.C0, f, false, -re1Var.Q.getX(), -re1Var.Q.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // xe7
    public final boolean h() {
        switch (this.c0) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // xe7
    public final void i() {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y42) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }

    @Override // xe7
    public final void n(boolean z) {
        switch (this.c0) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y42) this.d0).s1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }
}
