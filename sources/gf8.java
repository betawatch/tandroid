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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf8 implements oj, md, o28, ir5, lw7 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ gf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        hi8 hi8Var;
        int i;
        Bitmap n;
        int i2;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (imageReceiver == photoViewer.B4 && z && !z2) {
            if (!photoViewer.s1 && ((photoViewer.t4 == 1 || (i2 = photoViewer.d2) == 1 || i2 == 11) && photoViewer.D1 != null && (n = imageReceiver.n()) != null)) {
                kd8 kd8Var = photoViewer.D1;
                int i3 = imageReceiver.V;
                int i4 = photoViewer.d2;
                kd8Var.b(n, i3, (i4 == 1 || i4 == 11) ? false : true, true, photoViewer.E1, null, null);
            }
            if (photoViewer.x4.getVisibility() == 0) {
                photoViewer.f0.requestLayout();
            }
            photoViewer.N();
        }
        if (imageReceiver != photoViewer.B4 || !z || (hi8Var = photoViewer.d) == null || !hi8Var.J() || photoViewer.j5 || (i = photoViewer.d2) == 1 || i == 11) {
            return;
        }
        if (photoViewer.S5) {
            photoViewer.W1();
        } else {
            photoViewer.T5 = true;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        Drawable[] drawableArr = PhotoViewer.e9;
        this.a.o2(0);
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        ze8 ze8Var = photoViewer.u4;
        Rect rect = photoViewer.t2;
        Rect rect2 = new Rect(rect);
        fu5 I0 = ol.I0(e9dVar, false);
        int i = e9dVar.a.f(647).d;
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
            ol.r(ze8Var);
            if (photoViewer.e && photoViewer.m4 == 0) {
                ol.e3(ze8Var, 200L);
            }
        }
        return e9d.b;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        Drawable[] drawableArr = PhotoViewer.e9;
        this.a.F1(z, i, i2, false, false, false);
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }
}
