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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc8 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ rc8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // xjf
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
                b1b b1bVar = (b1b) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((pp6) photoViewer.j7.get(photoViewer.R4)).i);
                    e1b e1bVar = photoViewer.r5;
                    e1bVar.P = true;
                    e1bVar.I = b1bVar;
                    Bitmap m = photoViewer.E4.m();
                    int i2 = photoViewer.E4.Y;
                    b1b b1bVar2 = e1bVar.I;
                    photoViewer.E4.d0(b1bVar2 == null ? e1bVar.M : (isEmpty || m == null) ? b1bVar2.e() : e1bVar.f(m));
                    photoViewer.v5.setUndoCutState(true);
                    photoViewer.l2(true, true);
                    photoViewer.v5.post(new lc8(photoViewer, b2));
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                d41.F(photoViewer.i0, true).j();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer.P1.Q1 = photoViewer.O1.c();
                photoViewer.i0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.P1.S1);
                float M = (!(photoViewer.P1.w0 instanceof wse) || max <= 0) ? 0.0f : ((pm.q.y - max) - pm.M(80.0f)) - photoViewer.P1.getSelectedEntityBottom();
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
                ofFloat.addUpdateListener(new jc8(photoViewer, (byte) 9));
                photoViewer.G7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.G7;
                q33 q33Var = q33.h;
                valueAnimator2.setInterpolator(q33Var);
                photoViewer.G7.start();
                AnimatorSet animatorSet = photoViewer.N1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new jc8(photoViewer, (byte) 6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.N1 = animatorSet2;
                t08 t08Var = photoViewer.P1.P0;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(t08Var, (Property<t08, Float>) property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.P1.G0, (Property<c06, Float>) property, Math.min(0, pm.M(40.0f) + r15));
                h7 h7Var = photoViewer.P1.J0;
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, max > pm.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.P1.e0, (Property<qy7, Float>) property2, max > pm.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.P1.f0, (Property<uy7, Float>) property2, max > pm.M(20.0f) ? 0.0f : 1.0f), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(q33Var);
                animatorSet2.start();
                ue8 ue8Var = photoViewer.P1;
                zy7 zy7Var = ue8Var.Y0;
                if (zy7Var != null) {
                    if (ue8Var.Q1) {
                        zy7Var.a(R.drawable.input_smile);
                    } else if (ue8Var.P1) {
                        zy7Var.a(R.drawable.input_keyboard);
                    } else {
                        zy7Var.a(R.drawable.msg_add);
                    }
                }
                TextView textView = ue8Var.d1;
                if (ue8Var.Q1 || ue8Var.P1) {
                    z = false;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                pm.T3(1.0f, textView, z, z2);
                pm.T3(1.0f, ue8Var.a1, (ue8Var.Q1 || ue8Var.P1) ? z2 : true, z2);
                pm.T3(1.0f, ue8Var.f1, (ue8Var.Q1 || ue8Var.P1) ? true : z2, z2);
                TextView textView2 = ue8Var.e1;
                if (!ue8Var.Q1 && !ue8Var.P1) {
                    z3 = z2;
                }
                pm.T3(1.0f, textView2, z3, z2);
                break;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                aof aofVar = photoViewer.J2;
                if (aofVar != null && photoViewer.F2 != null) {
                    if (photoViewer.O3) {
                        photoViewer.J3 = (byte) 2;
                    }
                    aofVar.z0(null);
                    photoViewer.J2.z0(photoViewer.F2);
                    photoViewer.F2.setVisibility(0);
                    photoViewer.I3 = false;
                    photoViewer.i0.invalidate();
                    if (photoViewer.J2.c0()) {
                        pm.i3(new lc8(photoViewer, (byte) 20), 500L);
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
                vp6 vp6Var = (vp6) obj;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                if (!photoViewer.s5.b.U && (i = photoViewer.R4) >= 0 && i < photoViewer.j7.size() && (photoViewer.j7.get(photoViewer.R4) instanceof vp6)) {
                    xf8 xf8Var = photoViewer.s5;
                    bv4 bv4Var = xf8Var.h;
                    if (bv4Var != null) {
                        bv4Var.dismiss();
                        xf8Var.h = null;
                    }
                    photoViewer.s5.b.setLoading(true);
                    Utilities.e.b(new az6(photoViewer, vp6Var, (vp6) photoViewer.j7.get(photoViewer.R4), PhotoViewer.y0(), (byte) 23));
                    break;
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.m9;
                Object obj2 = photoViewer.j7.get(photoViewer.R4);
                if (obj2 instanceof vp6) {
                    ((vp6) obj2).x = num.intValue();
                } else if (obj2 instanceof zp6) {
                    ((zp6) obj2).x = num.intValue();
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
                    photoViewer.f8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * b50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-b50.d(46.0f, num2.intValue(), 0)));
                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-b50.d(46.0f, num2.intValue(), 0)));
                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-b50.d(46.0f, num2.intValue(), 0)));
                gc1 gc1Var = photoViewer.Y1.Q;
                if (gc1Var != null) {
                    gc1Var.setTranslationY((-num2.intValue()) - pm.M(14.0f));
                    break;
                }
                break;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.m9;
                Object obj3 = photoViewer.j7.get(photoViewer.R4);
                if (obj3 instanceof vp6) {
                    ((vp6) obj3).x = num3.intValue();
                } else if (obj3 instanceof zp6) {
                    ((zp6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.W1();
                }
                photoViewer.Y1.setTimer(num3.intValue());
                break;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.m9;
                gc1 gc1Var2 = photoViewer.Z1.Q;
                if (gc1Var2 != null) {
                    gc1Var2.setTranslationY(num4.intValue());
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
                cof cofVar = photoViewer.o7;
                if (cofVar != null) {
                    String d = cof.d();
                    cofVar.c();
                    cof.i(str);
                    cofVar.a(true);
                    j5b j5bVar = cofVar.b;
                    if (j5bVar != null && str != null && (strArr = cofVar.i) != null) {
                        cofVar.j.h = new fqa((Object) cofVar, (Object) strArr, d, (Object) j5bVar, (byte) 28);
                    }
                    cofVar.a.a();
                    break;
                }
                break;
        }
    }
}
