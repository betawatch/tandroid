// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lc1 extends z57 {
    public final /* synthetic */ byte W;
    public final /* synthetic */ KeyEvent.Callback a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lc1(KeyEvent.Callback callback, Context context, long j, e eVar, stb stbVar, byte b) {
        super(context, j, 0L, eVar, stbVar);
        this.W = b;
        this.a0 = callback;
    }

    @Override // z57
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.W) {
            case 0:
                pc1 pc1Var = (pc1) this.a0;
                Paint paint = pc1Var.e;
                RectF rectF = pc1Var.z0;
                rectF.set(rect);
                boolean g = pc1Var.g();
                um0 um0Var = pc1Var.U;
                if (!g) {
                    Paint c = um0Var.c(1.0f);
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
                    pc1Var.h(um0Var, canvas, pc1Var.z0, f, false, -pc1Var.N.getX(), -pc1Var.N.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // z57
    public final boolean h() {
        switch (this.W) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // z57
    public final void i() {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                    break;
                }
                break;
        }
    }

    @Override // z57
    public final void n(boolean z) {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                    break;
                }
                break;
        }
    }
}
