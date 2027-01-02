// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.w;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc8 implements qk, te, c18, zo5, vu7 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ sc8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.a.p2(0);
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        lc8 lc8Var = photoViewer.x4;
        Rect rect = photoViewer.w2;
        Rect rect2 = new Rect(rect);
        wr5 J0 = pm.J0(mbgVar, false);
        int i = mbgVar.a.f(647).d;
        int i2 = J0.a;
        int i3 = J0.b;
        int i4 = J0.c;
        rect.set(i2, i3, i4, i);
        if (!rect2.equals(rect)) {
            byte b = photoViewer.p4;
            if (b == 1 || b == 3) {
                ClippingImageView clippingImageView = photoViewer.l0;
                clippingImageView.setTranslationX(clippingImageView.getTranslationX() - rect.left);
                photoViewer.m4[0][2] = photoViewer.l0.getTranslationX();
            }
            w wVar = photoViewer.k0;
            if (wVar != null) {
                wVar.requestLayout();
            }
        }
        View view2 = photoViewer.n0;
        if (view2 != null) {
            photoViewer.o0 = rect.bottom;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int i5 = photoViewer.o0;
            marginLayoutParams.height = i5;
            marginLayoutParams.bottomMargin = (-i5) / 2;
            photoViewer.n0.setLayoutParams(marginLayoutParams);
        }
        photoViewer.i0.setPadding(i2, 0, i4, 0);
        if (photoViewer.J != null) {
            pm.r(lc8Var);
            if (photoViewer.e && photoViewer.p4 == 0) {
                pm.i3(lc8Var, 200L);
            }
        }
        return mbg.b;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.a.G1(z, i, i2, false, false, false);
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qf8 qf8Var;
        int i;
        Bitmap m;
        int i2;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        if (imageReceiver == photoViewer.E4 && z && !z2) {
            if (!photoViewer.v1 && ((photoViewer.w4 == 1 || (i2 = photoViewer.g2) == 1 || i2 == 11) && photoViewer.G1 != null && (m = imageReceiver.m()) != null)) {
                xa8 xa8Var = photoViewer.G1;
                int i3 = imageReceiver.Y;
                int i4 = photoViewer.g2;
                xa8Var.b(m, i3, (i4 == 1 || i4 == 11) ? false : true, true, photoViewer.H1, null, null);
            }
            if (photoViewer.A4.getVisibility() == 0) {
                photoViewer.i0.requestLayout();
            }
            photoViewer.N();
        }
        if (imageReceiver != photoViewer.E4 || !z || (qf8Var = photoViewer.d) == null || !qf8Var.J() || photoViewer.m5 || (i = photoViewer.g2) == 1 || i == 11) {
            return;
        }
        if (photoViewer.V5) {
            photoViewer.X1();
        } else {
            photoViewer.W5 = true;
        }
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }
}
