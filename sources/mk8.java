// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk8 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ mk8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // cqc
    public final void a(Object obj) {
        boolean z;
        boolean z2;
        int i;
        byte b = this.a;
        byte b2 = 6;
        boolean z3 = true;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                dfb dfbVar = (dfb) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((pv6) photoViewer.g7.get(photoViewer.O4)).i);
                    gfb gfbVar = photoViewer.o5;
                    gfbVar.M = true;
                    gfbVar.F = dfbVar;
                    Bitmap m = photoViewer.B4.m();
                    int i2 = photoViewer.B4.V;
                    dfb dfbVar2 = gfbVar.F;
                    photoViewer.B4.d0(dfbVar2 == null ? gfbVar.J : (isEmpty || m == null) ? dfbVar2.e() : gfbVar.f(m));
                    photoViewer.s5.setUndoCutState(true);
                    photoViewer.l2(true, true);
                    photoViewer.s5.post(new gk8(photoViewer, b2));
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                j41.F(photoViewer.f0, true).j();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.M1.N1 = photoViewer.L1.c();
                photoViewer.f0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.M1.P1);
                float M = (!(photoViewer.M1.t0 instanceof hyb) || max <= 0) ? 0.0f : ((bm.q.y - max) - bm.M(80.0f)) - photoViewer.M1.getSelectedEntityBottom();
                ValueAnimator valueAnimator = photoViewer.z7;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    photoViewer.z7 = null;
                }
                if (photoViewer.t4 != 3) {
                    M = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(photoViewer.Y5, M);
                photoViewer.z7 = ofFloat;
                ofFloat.addUpdateListener(new ek8(photoViewer, (byte) 9));
                photoViewer.z7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.z7;
                a73 a73Var = a73.h;
                valueAnimator2.setInterpolator(a73Var);
                photoViewer.z7.start();
                AnimatorSet animatorSet = photoViewer.K1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new ek8(photoViewer, b2));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.K1 = animatorSet2;
                o78 o78Var = photoViewer.M1.M0;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o78Var, (Property<o78, Float>) property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.M1.D0, (Property<u56, Float>) property, Math.min(0, bm.M(40.0f) + r15));
                h7 h7Var = photoViewer.M1.G0;
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, max > bm.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.M1.b0, (Property<h58, Float>) property2, max > bm.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.M1.c0, (Property<m58, Float>) property2, max > bm.M(20.0f) ? 0.0f : 1.0f), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(a73Var);
                animatorSet2.start();
                sm8 sm8Var = photoViewer.M1;
                r58 r58Var = sm8Var.V0;
                if (r58Var != null) {
                    if (sm8Var.N1) {
                        r58Var.a(R.drawable.input_smile);
                    } else if (sm8Var.M1) {
                        r58Var.a(R.drawable.input_keyboard);
                    } else {
                        r58Var.a(R.drawable.msg_add);
                    }
                }
                TextView textView = sm8Var.a1;
                if (sm8Var.N1 || sm8Var.M1) {
                    z = false;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                bm.S3(1.0f, textView, z, z2);
                bm.S3(1.0f, sm8Var.X0, (sm8Var.N1 || sm8Var.M1) ? z2 : true, z2);
                bm.S3(1.0f, sm8Var.c1, (sm8Var.N1 || sm8Var.M1) ? true : z2, z2);
                TextView textView2 = sm8Var.b1;
                if (!sm8Var.N1 && !sm8Var.M1) {
                    z3 = z2;
                }
                bm.S3(1.0f, textView2, z3, z2);
                break;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                ctc ctcVar = photoViewer.G2;
                if (ctcVar != null && photoViewer.C2 != null) {
                    if (photoViewer.L3) {
                        photoViewer.G3 = (byte) 2;
                    }
                    ctcVar.z0(null);
                    photoViewer.G2.z0(photoViewer.C2);
                    photoViewer.C2.setVisibility(0);
                    photoViewer.F3 = false;
                    photoViewer.f0.invalidate();
                    if (photoViewer.G2.c0()) {
                        bm.h3(new gk8(photoViewer, (byte) 17), 500L);
                    } else {
                        photoViewer.Z8 = true;
                        photoViewer.r(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 4:
                xv6 xv6Var = (xv6) obj;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                if (!photoViewer.p5.b.R && (i = photoViewer.O4) >= 0 && i < photoViewer.g7.size() && (photoViewer.g7.get(photoViewer.O4) instanceof xv6)) {
                    xn8 xn8Var = photoViewer.p5;
                    py4 py4Var = xn8Var.h;
                    if (py4Var != null) {
                        py4Var.dismiss();
                        xn8Var.h = null;
                    }
                    photoViewer.p5.b.setLoading(true);
                    Utilities.e.b(new h67(photoViewer, xv6Var, (xv6) photoViewer.g7.get(photoViewer.O4), PhotoViewer.y0(), (byte) 20));
                    break;
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.f9;
                Object obj2 = photoViewer.g7.get(photoViewer.O4);
                if (obj2 instanceof xv6) {
                    ((xv6) obj2).x = num.intValue();
                } else if (obj2 instanceof bw6) {
                    ((bw6) obj2).x = num.intValue();
                }
                if (num.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.W1();
                }
                photoViewer.W1.setTimer(num.intValue());
                break;
            case 6:
                Integer num2 = (Integer) obj;
                Drawable[] drawableArr7 = PhotoViewer.f9;
                FrameLayout frameLayout = photoViewer.Y7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.Y7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, num2.intValue(), 0)));
                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, num2.intValue(), 0)));
                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, num2.intValue(), 0)));
                wc1 wc1Var = photoViewer.V1.N;
                if (wc1Var != null) {
                    wc1Var.setTranslationY((-num2.intValue()) - bm.M(14.0f));
                    break;
                }
                break;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.f9;
                Object obj3 = photoViewer.g7.get(photoViewer.O4);
                if (obj3 instanceof xv6) {
                    ((xv6) obj3).x = num3.intValue();
                } else if (obj3 instanceof bw6) {
                    ((bw6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.W1();
                }
                photoViewer.V1.setTimer(num3.intValue());
                break;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.f9;
                wc1 wc1Var2 = photoViewer.W1.N;
                if (wc1Var2 != null) {
                    wc1Var2.setTranslationY(num4.intValue());
                    break;
                }
                break;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.f9;
                photoViewer.v(0, false);
                break;
            default:
                Drawable[] drawableArr11 = PhotoViewer.f9;
                photoViewer.v(0, false);
                break;
        }
    }
}
