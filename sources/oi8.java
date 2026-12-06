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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oi8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ oi8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        b32 b32Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                ze8 ze8Var = photoViewer.D1;
                if (ze8Var != null) {
                    boolean j = ze8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        qwb.s(imageView, svb.og, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.f6 = 0.0f;
                    photoViewer.f0.invalidate();
                    break;
                }
                break;
            case 1:
                photoViewer.t3 = null;
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q2();
                break;
            case 3:
                photoViewer.M1.i0(false);
                zi8 zi8Var = photoViewer.M1;
                zi8Var.U0.setTypeface(pd8.e(zi8Var.p1).j);
                zi8Var.z0.setVisibility(0);
                zi8Var.w0.setVisibility(0);
                zi8Var.x0.setVisibility(0);
                d48 d48Var = photoViewer.x4;
                d48Var.f = true;
                int childCount = d48Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    d48Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                photoViewer.d0().M.b(photoViewer.t4 != 0);
                c26 c26Var = photoViewer.L1;
                if (c26Var != null) {
                    c26Var.b(photoViewer.t4 != 3);
                }
                photoViewer.n6 = -1;
                float z1 = photoViewer.z1(false);
                photoViewer.Z5 = z1;
                photoViewer.d6 = z1;
                photoViewer.b6 = 0.0f;
                photoViewer.c6 = 0.0f;
                photoViewer.I2(z1);
                photoViewer.u2 = true;
                photoViewer.f0.invalidate();
                wj8 wj8Var = photoViewer.d;
                if (wj8Var == null || !wj8Var.P()) {
                    photoViewer.W0();
                    break;
                }
                break;
            case 4:
                AnimatorSet animatorSet = photoViewer.C1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.p1.setVisibility(8);
                    photoViewer.C1 = null;
                    break;
                }
                break;
            case 5:
                ul.e3(new k58(this, (byte) 26));
                break;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    gw1 gw1Var = photoViewer.k4;
                    if (gw1Var == null && (b32Var = photoViewer.b2) != null) {
                        e eVar = b32Var.k1;
                        if (eVar instanceof gw1) {
                            gw1Var = (gw1) eVar;
                        }
                    }
                    if (gw1Var != null) {
                        b58 b58Var = new b58(this, runnable, (byte) 28);
                        gw1Var.z6(b58Var);
                        ul.f3(b58Var, 1000L);
                        break;
                    } else {
                        runnable.run();
                        photoViewer.o4 = null;
                        break;
                    }
                }
                break;
            case 7:
                photoViewer.o6 = null;
                photoViewer.f0.invalidate();
                break;
            case 8:
                photoViewer.y3[0].setTag(null);
                break;
            default:
                photoViewer.y3[0].setTag(null);
                break;
        }
    }
}
