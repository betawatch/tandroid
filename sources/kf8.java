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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf8 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ kf8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // yjf
    public final void a(Object obj) {
        boolean z;
        boolean z2;
        int i;
        String[] strArr;
        byte b = this.a;
        byte b2 = 8;
        boolean z3 = true;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                b6b b6bVar = (b6b) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((xr6) photoViewer.j7.get(photoViewer.R4)).i);
                    e6b e6bVar = photoViewer.r5;
                    e6bVar.P = true;
                    e6bVar.I = b6bVar;
                    Bitmap m = photoViewer.E4.m();
                    int i2 = photoViewer.E4.Y;
                    b6b b6bVar2 = e6bVar.I;
                    photoViewer.E4.d0(b6bVar2 == null ? e6bVar.M : (isEmpty || m == null) ? b6bVar2.e() : e6bVar.f(m));
                    photoViewer.v5.setUndoCutState(true);
                    photoViewer.l2(true, true);
                    photoViewer.v5.post(new ef8(photoViewer, b2));
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                j41.F(photoViewer.i0, true).j();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer.P1.Q1 = photoViewer.O1.c();
                photoViewer.i0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.P1.S1);
                float M = (!(photoViewer.P1.w0 instanceof rse) || max <= 0) ? 0.0f : ((pm.q.y - max) - pm.M(80.0f)) - photoViewer.P1.getSelectedEntityBottom();
                ValueAnimator valueAnimator = photoViewer.G7;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    photoViewer.G7 = null;
                }
                if (photoViewer.w4 != 3) {
                    M = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(photoViewer.b6, M);
                photoViewer.G7 = ofFloat;
                ofFloat.addUpdateListener(new cf8(photoViewer, (byte) 9));
                photoViewer.G7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.G7;
                t43 t43Var = t43.h;
                valueAnimator2.setInterpolator(t43Var);
                photoViewer.G7.start();
                AnimatorSet animatorSet = photoViewer.N1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new cf8(photoViewer, (byte) 6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.N1 = animatorSet2;
                j38 j38Var = photoViewer.P1.P0;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(j38Var, (Property<j38, Float>) property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.P1.G0, (Property<f26, Float>) property, Math.min(0, pm.M(40.0f) + r15));
                h7 h7Var = photoViewer.P1.J0;
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, max > pm.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.P1.e0, (Property<g18, Float>) property2, max > pm.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.P1.f0, (Property<k18, Float>) property2, max > pm.M(20.0f) ? 0.0f : 1.0f), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(t43Var);
                animatorSet2.start();
                oh8 oh8Var = photoViewer.P1;
                p18 p18Var = oh8Var.Y0;
                if (p18Var != null) {
                    if (oh8Var.Q1) {
                        p18Var.a(R.drawable.input_smile);
                    } else if (oh8Var.P1) {
                        p18Var.a(R.drawable.input_keyboard);
                    } else {
                        p18Var.a(R.drawable.msg_add);
                    }
                }
                TextView textView = oh8Var.d1;
                if (oh8Var.Q1 || oh8Var.P1) {
                    z = false;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                pm.T3(1.0f, textView, z, z2);
                pm.T3(1.0f, oh8Var.a1, (oh8Var.Q1 || oh8Var.P1) ? z2 : true, z2);
                pm.T3(1.0f, oh8Var.f1, (oh8Var.Q1 || oh8Var.P1) ? true : z2, z2);
                TextView textView2 = oh8Var.e1;
                if (!oh8Var.Q1 && !oh8Var.P1) {
                    z3 = z2;
                }
                pm.T3(1.0f, textView2, z3, z2);
                break;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                bof bofVar = photoViewer.J2;
                if (bofVar != null && photoViewer.F2 != null) {
                    if (photoViewer.O3) {
                        photoViewer.J3 = (byte) 2;
                    }
                    bofVar.z0(null);
                    photoViewer.J2.z0(photoViewer.F2);
                    photoViewer.F2.setVisibility(0);
                    photoViewer.I3 = false;
                    photoViewer.i0.invalidate();
                    if (photoViewer.J2.c0()) {
                        pm.i3(new ef8(photoViewer, (byte) 20), 500L);
                    } else {
                        photoViewer.g9 = true;
                        photoViewer.r(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 4:
                ds6 ds6Var = (ds6) obj;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                if (!photoViewer.s5.b.U && (i = photoViewer.R4) >= 0 && i < photoViewer.j7.size() && (photoViewer.j7.get(photoViewer.R4) instanceof ds6)) {
                    ri8 ri8Var = photoViewer.s5;
                    vw4 vw4Var = ri8Var.h;
                    if (vw4Var != null) {
                        vw4Var.dismiss();
                        ri8Var.h = null;
                    }
                    photoViewer.s5.b.setLoading(true);
                    Utilities.e.b(new h17(photoViewer, ds6Var, (ds6) photoViewer.j7.get(photoViewer.R4), PhotoViewer.w0(), (byte) 23));
                    break;
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.m9;
                Object obj2 = photoViewer.j7.get(photoViewer.R4);
                if (obj2 instanceof ds6) {
                    ((ds6) obj2).x = num.intValue();
                } else if (obj2 instanceof hs6) {
                    ((hs6) obj2).x = num.intValue();
                }
                if (num.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.W1();
                }
                photoViewer.Z1.setTimer(num.intValue());
                break;
            case 6:
                Integer num2 = (Integer) obj;
                Drawable[] drawableArr7 = PhotoViewer.m9;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, num2.intValue(), 0)));
                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, num2.intValue(), 0)));
                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, num2.intValue(), 0)));
                mc1 mc1Var = photoViewer.Y1.Q;
                if (mc1Var != null) {
                    mc1Var.setTranslationY((-num2.intValue()) - pm.M(14.0f));
                    break;
                }
                break;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.m9;
                Object obj3 = photoViewer.j7.get(photoViewer.R4);
                if (obj3 instanceof ds6) {
                    ((ds6) obj3).x = num3.intValue();
                } else if (obj3 instanceof hs6) {
                    ((hs6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.W1();
                }
                photoViewer.Y1.setTimer(num3.intValue());
                break;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.m9;
                mc1 mc1Var2 = photoViewer.Z1.Q;
                if (mc1Var2 != null) {
                    mc1Var2.setTranslationY(num4.intValue());
                    break;
                }
                break;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.m9;
                photoViewer.v(0, false);
                break;
            case 10:
                Drawable[] drawableArr11 = PhotoViewer.m9;
                photoViewer.v(0, false);
                break;
            default:
                String str = (String) obj;
                Drawable[] drawableArr12 = PhotoViewer.m9;
                photoViewer.s0.p();
                dof dofVar = photoViewer.o7;
                if (dofVar != null) {
                    String d = dof.d();
                    dofVar.c();
                    dof.i(str);
                    dofVar.a(true);
                    qab qabVar = dofVar.b;
                    if (qabVar != null && str != null && (strArr = dofVar.i) != null) {
                        dofVar.j.h = new cva((Object) dofVar, (Object) strArr, d, (Object) qabVar, (byte) 28);
                    }
                    dofVar.a.a();
                    break;
                }
                break;
        }
    }
}
