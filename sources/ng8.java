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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng8 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ng8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // fkc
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
                pab pabVar = (pab) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((ps6) photoViewer.g7.get(photoViewer.O4)).i);
                    sab sabVar = photoViewer.o5;
                    sabVar.M = true;
                    sabVar.F = pabVar;
                    Bitmap n = photoViewer.B4.n();
                    int i2 = photoViewer.B4.V;
                    pab pabVar2 = sabVar.F;
                    photoViewer.B4.f0(pabVar2 == null ? sabVar.J : (isEmpty || n == null) ? pabVar2.e() : sabVar.f(n));
                    photoViewer.s5.setUndoCutState(true);
                    photoViewer.k2(true, true);
                    photoViewer.s5.post(new hg8(photoViewer, b2));
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                c41.F(photoViewer.f0, true).j();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.M1.f2 = photoViewer.L1.c();
                photoViewer.f0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.M1.h2);
                float M = (!(photoViewer.M1.M0 instanceof dtb) || max <= 0) ? 0.0f : ((pl.q.y - max) - pl.M(80.0f)) - photoViewer.M1.getSelectedEntityBottom();
                ValueAnimator valueAnimator = photoViewer.y7;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    photoViewer.y7 = null;
                }
                if (photoViewer.t4 != 3) {
                    M = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(photoViewer.Y5, M);
                photoViewer.y7 = ofFloat;
                ofFloat.addUpdateListener(new fg8(photoViewer, (byte) 9));
                photoViewer.y7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.y7;
                j63 j63Var = j63.h;
                valueAnimator2.setInterpolator(j63Var);
                photoViewer.y7.start();
                AnimatorSet animatorSet = photoViewer.K1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new fg8(photoViewer, b2));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.K1 = animatorSet2;
                m38 m38Var = photoViewer.M1.f1;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(m38Var, (Property<m38, Float>) property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.M1.W0, (Property<z26, Float>) property, Math.min(0, pl.M(40.0f) + r15));
                g7 g7Var = photoViewer.M1.Z0;
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(g7Var, (Property<g7, Float>) property2, max > pl.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.M1.u0, (Property<i18, Float>) property2, max > pl.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.M1.v0, (Property<n18, Float>) property2, max > pl.M(20.0f) ? 0.0f : 1.0f), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(j63Var);
                animatorSet2.start();
                ri8 ri8Var = photoViewer.M1;
                s18 s18Var = ri8Var.o1;
                if (s18Var != null) {
                    if (ri8Var.f2) {
                        s18Var.a(R.drawable.input_smile);
                    } else if (ri8Var.e2) {
                        s18Var.a(R.drawable.input_keyboard);
                    } else {
                        s18Var.a(R.drawable.msg_add);
                    }
                }
                TextView textView = ri8Var.s1;
                if (ri8Var.f2 || ri8Var.e2) {
                    z = false;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                pl.Q3(1.0f, textView, z, z2);
                pl.Q3(1.0f, ri8Var.q1, (ri8Var.f2 || ri8Var.e2) ? z2 : true, z2);
                pl.Q3(1.0f, ri8Var.u1, (ri8Var.f2 || ri8Var.e2) ? true : z2, z2);
                TextView textView2 = ri8Var.t1;
                if (!ri8Var.f2 && !ri8Var.e2) {
                    z3 = z2;
                }
                pl.Q3(1.0f, textView2, z3, z2);
                break;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                bnc bncVar = photoViewer.G2;
                if (bncVar != null && photoViewer.C2 != null) {
                    if (photoViewer.L3) {
                        photoViewer.G3 = (byte) 2;
                    }
                    bncVar.z0(null);
                    photoViewer.G2.z0(photoViewer.C2);
                    photoViewer.C2.setVisibility(0);
                    photoViewer.F3 = false;
                    photoViewer.f0.invalidate();
                    if (photoViewer.G2.c0()) {
                        pl.f3(new hg8(photoViewer, (byte) 17), 500L);
                    } else {
                        photoViewer.Y8 = true;
                        photoViewer.r(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 4:
                ws6 ws6Var = (ws6) obj;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                if (!photoViewer.p5.b.R && (i = photoViewer.O4) >= 0 && i < photoViewer.g7.size() && (photoViewer.g7.get(photoViewer.O4) instanceof ws6)) {
                    wj8 wj8Var = photoViewer.p5;
                    kx4 kx4Var = wj8Var.h;
                    if (kx4Var != null) {
                        kx4Var.dismiss();
                        wj8Var.h = null;
                    }
                    photoViewer.p5.b.setLoading(true);
                    Utilities.e.b(new w27(photoViewer, ws6Var, (ws6) photoViewer.g7.get(photoViewer.O4), PhotoViewer.x0(), (byte) 21));
                    break;
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.e9;
                Object obj2 = photoViewer.g7.get(photoViewer.O4);
                if (obj2 instanceof ws6) {
                    ((ws6) obj2).x = num.intValue();
                } else if (obj2 instanceof at6) {
                    ((at6) obj2).x = num.intValue();
                }
                if (num.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.V1();
                }
                photoViewer.W1.setTimer(num.intValue());
                break;
            case 6:
                Integer num2 = (Integer) obj;
                Drawable[] drawableArr7 = PhotoViewer.e9;
                FrameLayout frameLayout = photoViewer.X7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * a10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-a10.d(46.0f, num2.intValue(), 0)));
                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-a10.d(46.0f, num2.intValue(), 0)));
                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-a10.d(46.0f, num2.intValue(), 0)));
                mc1 mc1Var = photoViewer.V1.N;
                if (mc1Var != null) {
                    mc1Var.setTranslationY((-num2.intValue()) - pl.M(14.0f));
                    break;
                }
                break;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.e9;
                Object obj3 = photoViewer.g7.get(photoViewer.O4);
                if (obj3 instanceof ws6) {
                    ((ws6) obj3).x = num3.intValue();
                } else if (obj3 instanceof at6) {
                    ((at6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.V1();
                }
                photoViewer.V1.setTimer(num3.intValue());
                break;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.e9;
                mc1 mc1Var2 = photoViewer.W1.N;
                if (mc1Var2 != null) {
                    mc1Var2.setTranslationY(num4.intValue());
                    break;
                }
                break;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.e9;
                photoViewer.v(0, false);
                break;
            default:
                Drawable[] drawableArr11 = PhotoViewer.e9;
                photoViewer.v(0, false);
                break;
        }
    }
}
