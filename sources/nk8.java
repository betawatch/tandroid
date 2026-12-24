// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk8 implements bk, vd, x78, ku5, l18 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ nk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.a.G1(z, i, i2, false, false, false);
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        gk8 gk8Var = photoViewer.u4;
        Rect rect = photoViewer.t2;
        Rect rect2 = new Rect(rect);
        hx5 J0 = bm.J0(bhdVar, false);
        int i = bhdVar.a.f(647).d;
        int i2 = J0.a;
        int i3 = J0.b;
        int i4 = J0.c;
        rect.set(i2, i3, i4, i);
        if (!rect2.equals(rect)) {
            byte b = photoViewer.m4;
            if (b == 1 || b == 3) {
                ClippingImageView clippingImageView = photoViewer.i0;
                clippingImageView.setTranslationX(clippingImageView.getTranslationX() - rect.left);
                photoViewer.j4[0][2] = photoViewer.i0.getTranslationX();
            }
            z zVar = photoViewer.h0;
            if (zVar != null) {
                zVar.requestLayout();
            }
        }
        View view2 = photoViewer.k0;
        if (view2 != null) {
            photoViewer.l0 = rect.bottom;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int i5 = photoViewer.l0;
            marginLayoutParams.height = i5;
            marginLayoutParams.bottomMargin = (-i5) / 2;
            photoViewer.k0.setLayoutParams(marginLayoutParams);
        }
        photoViewer.f0.setPadding(i2, 0, i4, 0);
        if (photoViewer.G != null) {
            bm.r(gk8Var);
            if (photoViewer.e && photoViewer.m4 == 0) {
                bm.h3(gk8Var, 200L);
            }
        }
        return bhd.b;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.a.p2(0);
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qn8 qn8Var;
        int i;
        Bitmap m;
        int i2;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (imageReceiver == photoViewer.B4 && z && !z2) {
            if (!photoViewer.s1 && ((photoViewer.t4 == 1 || (i2 = photoViewer.d2) == 1 || i2 == 11) && photoViewer.D1 != null && (m = imageReceiver.m()) != null)) {
                si8 si8Var = photoViewer.D1;
                int i3 = imageReceiver.V;
                int i4 = photoViewer.d2;
                si8Var.b(m, i3, (i4 == 1 || i4 == 11) ? false : true, true, photoViewer.E1, null, null);
            }
            if (photoViewer.x4.getVisibility() == 0) {
                photoViewer.f0.requestLayout();
            }
            photoViewer.N();
        }
        if (imageReceiver != photoViewer.B4 || !z || (qn8Var = photoViewer.d) == null || !qn8Var.J() || photoViewer.j5 || (i = photoViewer.d2) == 1 || i == 11) {
            return;
        }
        if (photoViewer.S5) {
            photoViewer.X1();
        } else {
            photoViewer.T5 = true;
        }
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }
}
