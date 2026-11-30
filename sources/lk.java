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
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lk(Object obj, Object obj2, byte b) {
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
                cv1Var2.ta = floatValue3;
                cv1Var2.fragmentView.invalidate();
                cv1Var2.A0.invalidate();
                float f = 1.0f - floatValue3;
                float M = hl.M(8.0f) * f;
                cv1Var.p1.setTranslationY(M);
                cv1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-hl.M(8.0f)) * floatValue3;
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
                ((lu3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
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
                n92 n92Var = (n92) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n92Var.O.setAlpha(floatValue4);
                float f5 = 1.0f - floatValue4;
                n92Var.O.setTranslationY(((-r4.getHeight()) / 2.0f) * f5);
                n92Var.O.setScaleY((floatValue4 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-n92Var.O.getHeight()) * f5);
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
                p53 p53Var = (p53) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    p53.g((View) arrayList4.get(i), floatValue5);
                    i++;
                }
                p53Var.m.l0.invalidate();
                break;
            case 11:
                ((lc3) this.b).P((ub9) this.c);
                break;
            case 12:
                ah3 ah3Var = (ah3) this.b;
                xpa xpaVar = (xpa) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue6;
                xpaVar.setAlpha(f6);
                xpaVar.setTranslationY((-hl.M(5.0f)) * floatValue6);
                ah3Var.E.setAlpha(floatValue6);
                ah3Var.E.setTranslationY(hl.M(5.0f) * f6);
                break;
            case 13:
                ((gi3) this.b).M.Z4((fk3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 14:
                zi4 zi4Var = (zi4) this.b;
                ((sk) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) zi4Var.c).size()) {
                    if (!uk5.b) {
                        ((View) ((ArrayList) zi4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 15:
                rp4 rp4Var = (rp4) this.b;
                int[] iArr = (int[]) this.c;
                rp4Var.getClass();
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{fn2.f(floatValue7, iArr[0], rp4Var.h[0]), fn2.f(floatValue7, iArr[1], rp4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                rp4Var.b = linearGradient;
                linearGradient.setLocalMatrix(rp4Var.c);
                paint.setShader(rp4Var.b);
                rp4Var.a.r.put(0, paint);
                rp4Var.g.setColor(fn2.f(0.1f, fn2.f(floatValue7, iArr[1], rp4Var.h[1]), -1));
                rp4Var.f.setColor(fn2.f(0.1f, fn2.f(floatValue7, iArr[0], rp4Var.h[0]), -16777216));
                rp4Var.invalidateSelf();
                break;
            case 16:
                od5 od5Var = (od5) this.b;
                mc5 mc5Var = (mc5) this.c;
                od5Var.getClass();
                mc5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                od5Var.invalidate();
                break;
            case 17:
                MediaController mediaController = (MediaController) this.b;
                jjc jjcVar = (jjc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                jjcVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.Y != 1 ? 1.0f : 0.2f));
                break;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                View view = (View) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                hg8 hg8Var = photoViewer.F2;
                if (hg8Var != null) {
                    hg8Var.invalidateOutline();
                    break;
                }
                break;
            case 19:
                bh8 bh8Var = (bh8) this.b;
                ((ch8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bh8Var.invalidate();
                break;
            case 20:
                fh8 fh8Var = (fh8) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((wo8) fh8Var.c).v2;
                if (!(view2 instanceof fc2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((fc2) view2).r2();
                    break;
                }
            case 21:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue8 > 0.2f) {
                    zArr[0] = true;
                    if (qia.o() > 0) {
                        hl.X3(profileStoriesView);
                        hl.e3(new hk8(profileStoriesView, (byte) 18), 180L);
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
                g79 g79Var = (g79) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue9 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        g79Var.t0.b(g79Var.A0, false);
                    }
                    float f7 = (floatValue9 - 0.5f) / 0.5f;
                    g79Var.setRotationY((1.0f - f7) * (-90.0f));
                    g79Var.B0 = (f7 * 0.3f) + 0.7f;
                    g79Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue9 / 0.5f;
                    g79Var.setRotationY(90.0f * f8);
                    g79Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    g79Var.invalidate();
                    break;
                }
            case 24:
                kp kpVar = (kp) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - kpVar.b;
                ((ra9) kpVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                kpVar.b = intValue2;
                break;
            case 25:
                td1 td1Var = (td1) this.b;
                pi9 pi9Var = (pi9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                td1Var.a = intValue3;
                pi9Var.c(intValue3);
                break;
            case 26:
                so9 so9Var = (so9) this.b;
                View view3 = (View) this.c;
                so9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 27:
                y8b y8bVar = (y8b) this.b;
                k55[] k55VarArr = (k55[]) this.c;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < k55VarArr.length) {
                    y8bVar.c[i] = (y8bVar.d[i] * floatValue10) + ((1.0f - floatValue10) * y8bVar.e[i]);
                    i++;
                }
                y8bVar.invalidate();
                break;
            case 28:
                hjb hjbVar = (hjb) this.b;
                gjb gjbVar = (gjb) this.c;
                hjbVar.getClass();
                gjbVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hjbVar.i();
                break;
            default:
                ((View) ((e6d) ((du8) this.b).b).d.getParent()).invalidate();
                break;
        }
    }
}
