// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kk implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 0;
        switch (this.a) {
            case 0:
                a02 a02Var = (a02) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (a02Var != null) {
                    s12 s12Var = a02Var.b;
                    s12Var.G0 = -1;
                    s12Var.H0 = intValue;
                    s12Var.b.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                de0 de0Var = (de0) this.b;
                de0 de0Var2 = (de0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                de0Var.setScaleX(floatValue);
                de0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !de0Var2.getImageReceiver().B()) {
                    de0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    break;
                }
                break;
            case 2:
                pf0 pf0Var = (pf0) this.b;
                tk1 tk1Var = (tk1) this.c;
                tk1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = pf0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tk1 tk1Var2 = (tk1) obj;
                    if (tk1Var2 != tk1Var) {
                        tk1Var2.f = (int) ((tk1Var2.g / 255.0f) * (255 - tk1Var.f));
                    }
                }
                pf0Var.invalidate();
                break;
            case 3:
                pf0 pf0Var2 = (pf0) this.b;
                ok1 ok1Var = (ok1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = pf0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ok1 ok1Var2 = (ok1) obj2;
                    if (ok1Var2 == ok1Var) {
                        ok1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        ok1Var2.d = (int) ((1.0f - floatValue2) * ok1Var2.e);
                    }
                }
                pf0Var2.invalidate();
                break;
            case 4:
                ((gw) this.b).accept(Float.valueOf(((a21) this.c).getTranslationY()));
                break;
            case 5:
                ((d52) this.b).accept(Float.valueOf(((a21) this.c).getTranslationY()));
                break;
            case 6:
                cv1 cv1Var = (cv1) this.b;
                cv1 cv1Var2 = (cv1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var2.sa = floatValue3;
                cv1Var2.fragmentView.invalidate();
                cv1Var2.A0.invalidate();
                float f = 1.0f - floatValue3;
                float M = gl.M(8.0f) * f;
                cv1Var.p1.setTranslationY(M);
                cv1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-gl.M(8.0f)) * floatValue3;
                cv1Var2.p1.setTranslationY(f2);
                cv1Var2.p1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                cv1Var.p1.getAvatarImageView().setScaleX(f3);
                cv1Var.p1.getAvatarImageView().setScaleY(f3);
                cv1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                cv1Var2.p1.getAvatarImageView().setScaleX(f4);
                cv1Var2.p1.getAvatarImageView().setScaleY(f4);
                cv1Var2.p1.getAvatarImageView().setAlpha(f);
                zz1 zz1Var = cv1Var2.b1;
                if (zz1Var != null) {
                    zz1Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                u02 u02Var = (u02) this.b;
                ((hu3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                s12 s12Var2 = u02Var.d0;
                s12Var2.F1();
                k12 k12Var = s12Var2.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var2.d2;
                if (k12Var == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.m(s12Var2.i4);
                    break;
                }
                break;
            case 8:
                m92 m92Var = (m92) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m92Var.O.setAlpha(floatValue4);
                float f5 = 1.0f - floatValue4;
                m92Var.O.setTranslationY(((-r4.getHeight()) / 2.0f) * f5);
                m92Var.O.setScaleY((floatValue4 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-m92Var.O.getHeight()) * f5);
                    i++;
                }
                break;
            case 9:
                el1 el1Var = (el1) this.b;
                fl1 fl1Var = (fl1) this.c;
                el1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fl1Var.invalidate();
                break;
            case 10:
                n53 n53Var = (n53) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    n53.g((View) arrayList4.get(i), floatValue5);
                    i++;
                }
                n53Var.m.l0.invalidate();
                break;
            case 11:
                ((ic3) this.b).P((na9) this.c);
                break;
            case 12:
                xg3 xg3Var = (xg3) this.b;
                qoa qoaVar = (qoa) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue6;
                qoaVar.setAlpha(f6);
                qoaVar.setTranslationY((-gl.M(5.0f)) * floatValue6);
                xg3Var.E.setAlpha(floatValue6);
                xg3Var.E.setTranslationY(gl.M(5.0f) * f6);
                break;
            case 13:
                ((di3) this.b).M.Z4((ck3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 14:
                si4 si4Var = (si4) this.b;
                ((rk) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) si4Var.c).size()) {
                    if (!qj5.b) {
                        ((View) ((ArrayList) si4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 15:
                mp4 mp4Var = (mp4) this.b;
                int[] iArr = (int[]) this.c;
                mp4Var.getClass();
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{en2.f(floatValue7, iArr[0], mp4Var.h[0]), en2.f(floatValue7, iArr[1], mp4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                mp4Var.b = linearGradient;
                linearGradient.setLocalMatrix(mp4Var.c);
                paint.setShader(mp4Var.b);
                mp4Var.a.r.put(0, paint);
                mp4Var.g.setColor(en2.f(0.1f, en2.f(floatValue7, iArr[1], mp4Var.h[1]), -1));
                mp4Var.f.setColor(en2.f(0.1f, en2.f(floatValue7, iArr[0], mp4Var.h[0]), -16777216));
                mp4Var.invalidateSelf();
                break;
            case 16:
                kc5 kc5Var = (kc5) this.b;
                hb5 hb5Var = (hb5) this.c;
                kc5Var.getClass();
                hb5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                kc5Var.invalidate();
                break;
            case 17:
                MediaController mediaController = (MediaController) this.b;
                bic bicVar = (bic) this.c;
                String[] strArr = MediaController.W1;
                bicVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.Y != 1 ? 1.0f : 0.2f));
                break;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                View view = (View) this.c;
                Drawable[] drawableArr = PhotoViewer.d9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                ze8 ze8Var = photoViewer.F2;
                if (ze8Var != null) {
                    ze8Var.invalidateOutline();
                    break;
                }
                break;
            case 19:
                tf8 tf8Var = (tf8) this.b;
                ((uf8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tf8Var.invalidate();
                break;
            case 20:
                xf8 xf8Var = (xf8) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((on8) xf8Var.c).v2;
                if (!(view2 instanceof ec2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((ec2) view2).r2();
                    break;
                }
            case 21:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue8 > 0.2f) {
                    zArr[0] = true;
                    if (kha.o() > 0) {
                        gl.X3(profileStoriesView);
                        gl.e3(new om8(profileStoriesView, (byte) 18), 180L);
                    }
                }
                profileStoriesView.a0 = Math.max(1.0f, floatValue8);
                profileStoriesView.invalidate();
                break;
            case 22:
                TextView textView = (TextView) this.b;
                TextView textView2 = (TextView) this.c;
                textView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                textView2.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 23:
                a69 a69Var = (a69) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue9 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        a69Var.t0.b(a69Var.A0, false);
                    }
                    float f7 = (floatValue9 - 0.5f) / 0.5f;
                    a69Var.setRotationY((1.0f - f7) * (-90.0f));
                    a69Var.B0 = (f7 * 0.3f) + 0.7f;
                    a69Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue9 / 0.5f;
                    a69Var.setRotationY(90.0f * f8);
                    a69Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    a69Var.invalidate();
                    break;
                }
            case 24:
                kp kpVar = (kp) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - kpVar.b;
                ((l99) kpVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                kpVar.b = intValue2;
                break;
            case 25:
                ud1 ud1Var = (ud1) this.b;
                ud9 ud9Var = (ud9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ud1Var.a = intValue3;
                ud9Var.j(intValue3);
                break;
            case 26:
                ln9 ln9Var = (ln9) this.b;
                View view3 = (View) this.c;
                ln9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 27:
                r7b r7bVar = (r7b) this.b;
                g45[] g45VarArr = (g45[]) this.c;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < g45VarArr.length) {
                    r7bVar.c[i] = (r7bVar.d[i] * floatValue10) + ((1.0f - floatValue10) * r7bVar.e[i]);
                    i++;
                }
                r7bVar.invalidate();
                break;
            case 28:
                aib aibVar = (aib) this.b;
                zhb zhbVar = (zhb) this.c;
                aibVar.getClass();
                zhbVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aibVar.i();
                break;
            default:
                ((View) ((m4d) ((us8) this.b).b).d.getParent()).invalidate();
                break;
        }
    }
}
