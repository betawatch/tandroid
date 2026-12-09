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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai8 implements bk, vd, k58, bt5, gz7 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ ai8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.a.F1(z, i, i2, false, false, false);
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        dl8 dl8Var;
        int i;
        Bitmap n;
        int i2;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        if (imageReceiver == photoViewer.B4 && z && !z2) {
            if (!photoViewer.s1 && ((photoViewer.t4 == 1 || (i2 = photoViewer.d2) == 1 || i2 == 11) && photoViewer.D1 != null && (n = imageReceiver.n()) != null)) {
                eg8 eg8Var = photoViewer.D1;
                int i3 = imageReceiver.V;
                int i4 = photoViewer.d2;
                eg8Var.b(n, i3, (i4 == 1 || i4 == 11) ? false : true, true, photoViewer.E1, null, null);
            }
            if (photoViewer.x4.getVisibility() == 0) {
                photoViewer.f0.requestLayout();
            }
            photoViewer.N();
        }
        if (imageReceiver != photoViewer.B4 || !z || (dl8Var = photoViewer.d) == null || !dl8Var.J() || photoViewer.j5 || (i = photoViewer.d2) == 1 || i == 11) {
            return;
        }
        if (photoViewer.S5) {
            photoViewer.W1();
        } else {
            photoViewer.T5 = true;
        }
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        th8 th8Var = photoViewer.u4;
        Rect rect = photoViewer.t2;
        Rect rect2 = new Rect(rect);
        yv5 I0 = bm.I0(sbdVar, false);
        int i = sbdVar.a.f(647).d;
        int i2 = I0.a;
        int i3 = I0.b;
        int i4 = I0.c;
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
            bm.r(th8Var);
            if (photoViewer.e && photoViewer.m4 == 0) {
                bm.g3(th8Var, 200L);
            }
        }
        return sbd.b;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.a.o2(0);
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }
}
