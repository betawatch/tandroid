// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uq1 implements b90, lm8, zj1 {
    public final /* synthetic */ yv1 a;

    public /* synthetic */ uq1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // zj1
    public final void D0(boolean z) {
        tb2 tb2Var = this.a.Y;
        tb2Var.e = !z;
        tb2Var.invalidate();
    }

    @Override // zj1
    public final void K0(RectF rectF) {
        rectF.set(this.a.Y.r.V.m);
    }

    @Override // lm8
    public final TextureView M() {
        return this.a.U8;
    }

    @Override // zj1
    public final View X0() {
        return this.a.Y;
    }

    @Override // lm8
    public final void a0(xa7 xa7Var) {
        yv1 yv1Var;
        if (xa7Var == null) {
            return;
        }
        if (MediaController.x().H(xa7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.E0.getChildCount();
                yv1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (yv1Var.E0.getChildAt(i) instanceof od2) {
                    od2 od2Var = (od2) this.a.E0.getChildAt(i);
                    if (od2Var.getMessageObject() != null && od2Var.getMessageObject().j1() == xa7Var.j1()) {
                        rn l = od2Var.getPhotoImage().l();
                        if (l.f0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                zs1 zs1Var = this.a.fb;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                nm8 nm8Var = zs1Var.d;
                                Bitmap bitmap = nm8Var == null ? null : nm8Var.b.getBitmap(width, height);
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                tg4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            yv1Var.l6(true);
            MediaController x = MediaController.x();
            yv1 yv1Var2 = this.a;
            x.o0(yv1Var2.U8, yv1Var2.S8, yv1Var2.Q8, true);
        }
        this.a.E0.invalidate();
    }

    @Override // b90
    public final void dismiss() {
        m8 m8Var = this.a.p9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // lm8
    public final void i(xa7 xa7Var) {
        yv1 yv1Var = this.a;
        yv1Var.E0.P0(true);
        yv1Var.E0.I0();
        if (MediaController.x().H(xa7Var)) {
            yv1Var.q1.removeView(yv1Var.Q8);
            yv1Var.Q8 = null;
            yv1Var.U8 = null;
            yv1Var.S8 = null;
        }
        for (int i = 0; i < yv1Var.E0.getChildCount(); i++) {
            if (yv1Var.E0.getChildAt(i) instanceof od2) {
                od2 od2Var = (od2) yv1Var.E0.getChildAt(i);
                if (od2Var.getMessageObject() != null && od2Var.getMessageObject().j1() == xa7Var.j1()) {
                    od2Var.getPhotoImage().t0(false, true);
                }
            }
        }
    }

    @Override // b90
    public final void x(int i, int i2) {
        yv1 yv1Var = this.a;
        yv1Var.getMessagesController().c5(i, yv1Var.q6);
        if (yv1Var.z8 == null && yv1Var.y8 == null) {
            return;
        }
        yv1Var.o6();
        UndoView undoView = yv1Var.R3;
        if (undoView == null) {
            return;
        }
        long j = yv1Var.q6;
        qzc qzcVar = yv1Var.f;
        rzc rzcVar = yv1Var.z8;
        undoView.k(j, i2, qzcVar, Integer.valueOf(rzcVar != null ? rzcVar.ttl_period : yv1Var.y8.ttl_period), null, null);
    }

    @Override // b90
    public final void z() {
    }
}
