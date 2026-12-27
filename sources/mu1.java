// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mu1 implements vt8, jl1 {
    public final /* synthetic */ qx1 a;

    public /* synthetic */ mu1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    @Override // jl1
    public final View B0() {
        return this.a.Y;
    }

    @Override // vt8
    public final void M(hh7 hh7Var) {
        qx1 qx1Var;
        if (hh7Var == null) {
            return;
        }
        if (MediaController.x().H(hh7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.E0.getChildCount();
                qx1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (qx1Var.E0.getChildAt(i) instanceof vf2) {
                    vf2 vf2Var = (vf2) this.a.E0.getChildAt(i);
                    if (vf2Var.getMessageObject() != null && vf2Var.getMessageObject().i1() == hh7Var.i1()) {
                        fo l = vf2Var.getPhotoImage().l();
                        if (l.f0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                lu1 lu1Var = this.a.fb;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                xt8 xt8Var = lu1Var.d;
                                Bitmap bitmap = xt8Var == null ? null : xt8Var.b.getBitmap(width, height);
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                lk4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            qx1Var.l6(true);
            MediaController x = MediaController.x();
            qx1 qx1Var2 = this.a;
            x.o0(qx1Var2.U8, qx1Var2.S8, qx1Var2.Q8, true);
        }
        this.a.E0.invalidate();
    }

    @Override // jl1
    public final void d0(boolean z) {
        vd2 vd2Var = this.a.Y;
        vd2Var.e = !z;
        vd2Var.invalidate();
    }

    @Override // jl1
    public final void h0(RectF rectF) {
        rectF.set(this.a.Y.r.V.m);
    }

    @Override // vt8
    public final void k(hh7 hh7Var) {
        qx1 qx1Var = this.a;
        qx1Var.E0.P0(true);
        qx1Var.E0.I0();
        if (MediaController.x().H(hh7Var)) {
            qx1Var.q1.removeView(qx1Var.Q8);
            qx1Var.Q8 = null;
            qx1Var.U8 = null;
            qx1Var.S8 = null;
        }
        for (int i = 0; i < qx1Var.E0.getChildCount(); i++) {
            if (qx1Var.E0.getChildAt(i) instanceof vf2) {
                vf2 vf2Var = (vf2) qx1Var.E0.getChildAt(i);
                if (vf2Var.getMessageObject() != null && vf2Var.getMessageObject().i1() == hh7Var.i1()) {
                    vf2Var.getPhotoImage().u0(false, true);
                }
            }
        }
    }

    @Override // vt8
    public final TextureView z() {
        return this.a.U8;
    }
}
