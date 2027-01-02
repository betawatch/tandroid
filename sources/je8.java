// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class je8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ je8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        f12 f12Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                xa8 xa8Var = photoViewer.G1;
                if (xa8Var != null) {
                    boolean j = xa8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        fwe.s(imageView, eve.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.i6 = 0.0f;
                    photoViewer.i0.invalidate();
                    break;
                }
                break;
            case 1:
                photoViewer.w3 = null;
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.r2();
                break;
            case 3:
                photoViewer.P1.i0(false);
                ue8 ue8Var = photoViewer.P1;
                ue8Var.Y0.setTypeface(r98.e(ue8Var.u1).j);
                ue8Var.D0.setVisibility(0);
                ue8Var.A0.setVisibility(0);
                ue8Var.B0.setVisibility(0);
                d18 d18Var = photoViewer.A4;
                d18Var.f = true;
                int childCount = d18Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    d18Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                photoViewer.d0().P.b(photoViewer.w4 != 0);
                bz5 bz5Var = photoViewer.O1;
                if (bz5Var != null) {
                    bz5Var.b(photoViewer.w4 != 3);
                }
                photoViewer.q6 = -1;
                float A1 = photoViewer.A1(false);
                photoViewer.c6 = A1;
                photoViewer.g6 = A1;
                photoViewer.e6 = 0.0f;
                photoViewer.f6 = 0.0f;
                photoViewer.K2(A1);
                photoViewer.x2 = true;
                photoViewer.i0.invalidate();
                qf8 qf8Var = photoViewer.d;
                if (qf8Var == null || !qf8Var.P()) {
                    photoViewer.X0();
                    break;
                }
                break;
            case 4:
                AnimatorSet animatorSet = photoViewer.F1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.s1.setVisibility(8);
                    photoViewer.F1 = null;
                    break;
                }
                break;
            case 5:
                pm.h3(new rb8(this, (byte) 8));
                break;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    ku1 ku1Var = photoViewer.n4;
                    if (ku1Var == null && (f12Var = photoViewer.e2) != null) {
                        e eVar = f12Var.n1;
                        if (eVar instanceof ku1) {
                            ku1Var = (ku1) eVar;
                        }
                    }
                    if (ku1Var != null) {
                        j58 j58Var = new j58(this, runnable, (byte) 19);
                        ku1Var.G6(j58Var);
                        pm.i3(j58Var, 1000L);
                        break;
                    } else {
                        runnable.run();
                        photoViewer.r4 = null;
                        break;
                    }
                }
                break;
            case 7:
                photoViewer.r6 = null;
                photoViewer.i0.invalidate();
                break;
            case 8:
                photoViewer.B3[0].setTag(null);
                break;
            default:
                photoViewer.B3[0].setTag(null);
                break;
        }
    }
}
