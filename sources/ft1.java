// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ft1 implements rm8, xj1 {
    public final /* synthetic */ gw1 a;

    public /* synthetic */ ft1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // xj1
    public final View F() {
        return this.a.U;
    }

    @Override // rm8
    public final void h(xa7 xa7Var) {
        gw1 gw1Var = this.a;
        gw1Var.A0.O0(true);
        gw1Var.A0.H0();
        if (MediaController.y().H(xa7Var)) {
            gw1Var.m1.removeView(gw1Var.K8);
            gw1Var.K8 = null;
            gw1Var.N8 = null;
            gw1Var.M8 = null;
        }
        for (int i = 0; i < gw1Var.A0.getChildCount(); i++) {
            if (gw1Var.A0.getChildAt(i) instanceof yd2) {
                yd2 yd2Var = (yd2) gw1Var.A0.getChildAt(i);
                if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().f1() == xa7Var.f1()) {
                    yd2Var.getPhotoImage().v0(false, true);
                }
            }
        }
    }

    @Override // rm8
    public final TextureView m0() {
        return this.a.N8;
    }

    @Override // xj1
    public final void s(boolean z) {
        ac2 ac2Var = this.a.U;
        ac2Var.e = !z;
        ac2Var.invalidate();
    }

    @Override // xj1
    public final void w(RectF rectF) {
        rectF.set(this.a.U.r.T.m);
    }

    @Override // rm8
    public final void w0(xa7 xa7Var) {
        gw1 gw1Var;
        if (xa7Var == null) {
            return;
        }
        if (MediaController.y().H(xa7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                gw1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (gw1Var.A0.getChildAt(i) instanceof yd2) {
                    yd2 yd2Var = (yd2) this.a.A0.getChildAt(i);
                    if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().f1() == xa7Var.f1()) {
                        fn m = yd2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                et1 et1Var = this.a.Ya;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                tm8 tm8Var = et1Var.d;
                                Bitmap bitmap = tm8Var == null ? null : tm8Var.b.getBitmap(width, height);
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                zf4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            gw1Var.d6(true);
            MediaController y = MediaController.y();
            gw1 gw1Var2 = this.a;
            y.o0(gw1Var2.N8, gw1Var2.M8, gw1Var2.K8, true);
        }
        this.a.A0.invalidate();
    }
}
