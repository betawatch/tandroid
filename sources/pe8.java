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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe8 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ pe8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // vhc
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
                j8b j8bVar = (j8b) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((kr6) photoViewer.g7.get(photoViewer.O4)).i);
                    m8b m8bVar = photoViewer.o5;
                    m8bVar.M = true;
                    m8bVar.F = j8bVar;
                    Bitmap n = photoViewer.B4.n();
                    int i2 = photoViewer.B4.V;
                    j8b j8bVar2 = m8bVar.F;
                    photoViewer.B4.f0(j8bVar2 == null ? m8bVar.J : (isEmpty || n == null) ? j8bVar2.e() : m8bVar.f(n));
                    photoViewer.s5.setUndoCutState(true);
                    photoViewer.k2(true, true);
                    photoViewer.s5.post(new je8(photoViewer, b2));
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                p31.F(photoViewer.f0, true).j();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.M1.b2 = photoViewer.L1.c();
                photoViewer.f0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.M1.d2);
                float M = (!(photoViewer.M1.I0 instanceof xqb) || max <= 0) ? 0.0f : ((gl.q.y - max) - gl.M(80.0f)) - photoViewer.M1.getSelectedEntityBottom();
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
                ofFloat.addUpdateListener(new he8(photoViewer, (byte) 9));
                photoViewer.y7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.y7;
                q53 q53Var = q53.h;
                valueAnimator2.setInterpolator(q53Var);
                photoViewer.y7.start();
                AnimatorSet animatorSet = photoViewer.K1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new he8(photoViewer, b2));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.K1 = animatorSet2;
                p18 p18Var = photoViewer.M1.b1;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(p18Var, (Property<p18, Float>) property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.M1.S0, (Property<u16, Float>) property, Math.min(0, gl.M(40.0f) + r15));
                f7 f7Var = photoViewer.M1.V0;
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(f7Var, (Property<f7, Float>) property2, max > gl.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.M1.q0, (Property<lz7, Float>) property2, max > gl.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.M1.r0, (Property<qz7, Float>) property2, max > gl.M(20.0f) ? 0.0f : 1.0f), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(q53Var);
                animatorSet2.start();
                ug8 ug8Var = photoViewer.M1;
                vz7 vz7Var = ug8Var.k1;
                if (vz7Var != null) {
                    if (ug8Var.b2) {
                        vz7Var.a(R.drawable.input_smile);
                    } else if (ug8Var.a2) {
                        vz7Var.a(R.drawable.input_keyboard);
                    } else {
                        vz7Var.a(R.drawable.msg_add);
                    }
                }
                TextView textView = ug8Var.o1;
                if (ug8Var.b2 || ug8Var.a2) {
                    z = false;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                gl.P3(1.0f, textView, z, z2);
                gl.P3(1.0f, ug8Var.m1, (ug8Var.b2 || ug8Var.a2) ? z2 : true, z2);
                gl.P3(1.0f, ug8Var.q1, (ug8Var.b2 || ug8Var.a2) ? true : z2, z2);
                TextView textView2 = ug8Var.p1;
                if (!ug8Var.b2 && !ug8Var.a2) {
                    z3 = z2;
                }
                gl.P3(1.0f, textView2, z3, z2);
                break;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                rkc rkcVar = photoViewer.G2;
                if (rkcVar != null && photoViewer.C2 != null) {
                    if (photoViewer.L3) {
                        photoViewer.G3 = (byte) 2;
                    }
                    rkcVar.z0(null);
                    photoViewer.G2.z0(photoViewer.C2);
                    photoViewer.C2.setVisibility(0);
                    photoViewer.F3 = false;
                    photoViewer.f0.invalidate();
                    if (photoViewer.G2.c0()) {
                        gl.e3(new je8(photoViewer, (byte) 17), 500L);
                    } else {
                        photoViewer.Y8 = true;
                        photoViewer.q(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 4:
                rr6 rr6Var = (rr6) obj;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                if (!photoViewer.p5.b.R && (i = photoViewer.O4) >= 0 && i < photoViewer.g7.size() && (photoViewer.g7.get(photoViewer.O4) instanceof rr6)) {
                    yh8 yh8Var = photoViewer.p5;
                    gw4 gw4Var = yh8Var.h;
                    if (gw4Var != null) {
                        gw4Var.dismiss();
                        yh8Var.h = null;
                    }
                    photoViewer.p5.b.setLoading(true);
                    Utilities.e.c(new r17(photoViewer, rr6Var, (rr6) photoViewer.g7.get(photoViewer.O4), PhotoViewer.x0(), (byte) 21));
                    break;
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.e9;
                Object obj2 = photoViewer.g7.get(photoViewer.O4);
                if (obj2 instanceof rr6) {
                    ((rr6) obj2).x = num.intValue();
                } else if (obj2 instanceof vr6) {
                    ((vr6) obj2).x = num.intValue();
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
                    photoViewer.X7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * m00.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-m00.d(46.0f, num2.intValue(), 0)));
                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-m00.d(46.0f, num2.intValue(), 0)));
                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-m00.d(46.0f, num2.intValue(), 0)));
                zb1 zb1Var = photoViewer.V1.N;
                if (zb1Var != null) {
                    zb1Var.setTranslationY((-num2.intValue()) - gl.M(14.0f));
                    break;
                }
                break;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.e9;
                Object obj3 = photoViewer.g7.get(photoViewer.O4);
                if (obj3 instanceof rr6) {
                    ((rr6) obj3).x = num3.intValue();
                } else if (obj3 instanceof vr6) {
                    ((vr6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.V1();
                }
                photoViewer.V1.setTimer(num3.intValue());
                break;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.e9;
                zb1 zb1Var2 = photoViewer.W1.N;
                if (zb1Var2 != null) {
                    zb1Var2.setTranslationY(num4.intValue());
                    break;
                }
                break;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.e9;
                photoViewer.u(0, false);
                break;
            default:
                Drawable[] drawableArr11 = PhotoViewer.e9;
                photoViewer.u(0, false);
                break;
        }
    }
}
