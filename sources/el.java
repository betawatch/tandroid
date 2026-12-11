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
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class el implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ el(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 0;
        switch (this.a) {
            case 0:
                e12 e12Var = (e12) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (e12Var != null) {
                    e12Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                lf0 lf0Var = (lf0) this.b;
                lf0 lf0Var2 = (lf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lf0Var.setScaleX(floatValue);
                lf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !lf0Var2.getImageReceiver().B()) {
                    lf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    break;
                }
                break;
            case 2:
                xg0 xg0Var = (xg0) this.b;
                am1 am1Var = (am1) this.c;
                am1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = xg0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    am1 am1Var2 = (am1) obj;
                    if (am1Var2 != am1Var) {
                        am1Var2.f = (int) ((am1Var2.g / 255.0f) * (255 - am1Var.f));
                    }
                }
                xg0Var.invalidate();
                break;
            case 3:
                xg0 xg0Var2 = (xg0) this.b;
                vl1 vl1Var = (vl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = xg0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    vl1 vl1Var2 = (vl1) obj2;
                    if (vl1Var2 == vl1Var) {
                        vl1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        vl1Var2.d = (int) ((1.0f - floatValue2) * vl1Var2.e);
                    }
                }
                xg0Var2.invalidate();
                break;
            case 4:
                ((cx) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                break;
            case 5:
                ((p62) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                break;
            case 6:
                hw1 hw1Var = (hw1) this.b;
                hw1 hw1Var2 = (hw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var2.xa = floatValue3;
                hw1Var2.fragmentView.invalidate();
                hw1Var2.A0.invalidate();
                float f = 1.0f - floatValue3;
                float M = am.M(8.0f) * f;
                hw1Var.p1.setTranslationY(M);
                hw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-am.M(8.0f)) * floatValue3;
                hw1Var2.p1.setTranslationY(f2);
                hw1Var2.p1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                hw1Var.p1.getAvatarImageView().setScaleX(f3);
                hw1Var.p1.getAvatarImageView().setScaleY(f3);
                hw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                hw1Var2.p1.getAvatarImageView().setScaleX(f4);
                hw1Var2.p1.getAvatarImageView().setScaleY(f4);
                hw1Var2.p1.getAvatarImageView().setAlpha(f);
                d12 d12Var = hw1Var2.b1;
                if (d12Var != null) {
                    d12Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                b32 b32Var = (b32) this.b;
                p22 p22Var = (p22) this.c;
                if (b32Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    b32Var.f3.t = floatValue4;
                    p22Var.setTranslationY(-floatValue4);
                    k22 k22Var = b32Var.d;
                    if (k22Var != null) {
                        k22Var.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                y12 y12Var = (y12) this.b;
                ((hw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                b32 b32Var2 = y12Var.h0;
                b32Var2.l1();
                p22 p22Var2 = b32Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var2.p1;
                if (p22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    break;
                }
                break;
            case 9:
                cb2 cb2Var = (cb2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cb2Var.O.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                cb2Var.O.setTranslationY(((-r5.getHeight()) / 2.0f) * f5);
                cb2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-cb2Var.O.getHeight()) * f5);
                    i++;
                }
                break;
            case 10:
                lm1 lm1Var = (lm1) this.b;
                mm1 mm1Var = (mm1) this.c;
                lm1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mm1Var.invalidate();
                break;
            case 11:
                l73 l73Var = (l73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    l73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                l73Var.m.l0.invalidate();
                break;
            case 12:
                ((he3) this.b).P((zf9) this.c);
                break;
            case 13:
                xi3 xi3Var = (xi3) this.b;
                kua kuaVar = (kua) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                kuaVar.setAlpha(f6);
                kuaVar.setTranslationY((-am.M(5.0f)) * floatValue7);
                xi3Var.E.setAlpha(floatValue7);
                xi3Var.E.setTranslationY(am.M(5.0f) * f6);
                break;
            case 14:
                ((bk3) this.b).M.b5((zl3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                hl4 hl4Var = (hl4) this.b;
                ((ll) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) hl4Var.c).size()) {
                    if (!do5.b) {
                        ((View) ((ArrayList) hl4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 16:
                ed4 ed4Var = (ed4) this.b;
                HashSet hashSet = (HashSet) this.c;
                ed4Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = ed4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    zc4 zc4Var = (zc4) obj3;
                    if (!hashSet.contains(zc4Var.getTag())) {
                        zc4Var.setAlpha(Math.min(1.0f, ed4Var.I * 1.3f));
                    }
                }
                ed4Var.requestLayout();
                break;
            case 17:
                ed4 ed4Var2 = (ed4) this.b;
                g04 g04Var = (g04) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed4Var2.G = floatValue8;
                float B = ku2.B(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < ed4Var2.getChildCount()) {
                    ed4Var2.getChildAt(i).setAlpha(B);
                    i++;
                }
                ed4Var2.requestLayout();
                if (ed4Var2.G * ed4Var2.F < 1.0f) {
                    g04Var.run();
                    break;
                }
                break;
            case 18:
                wr4 wr4Var = (wr4) this.b;
                int[] iArr = (int[]) this.c;
                wr4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{vo2.f(floatValue9, iArr[0], wr4Var.h[0]), vo2.f(floatValue9, iArr[1], wr4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                wr4Var.b = linearGradient;
                linearGradient.setLocalMatrix(wr4Var.c);
                paint.setShader(wr4Var.b);
                wr4Var.a.r.put(0, paint);
                wr4Var.g.setColor(vo2.f(0.1f, vo2.f(floatValue9, iArr[1], wr4Var.h[1]), -1));
                wr4Var.f.setColor(vo2.f(0.1f, vo2.f(floatValue9, iArr[0], wr4Var.h[0]), -16777216));
                wr4Var.invalidateSelf();
                break;
            case 19:
                zg5 zg5Var = (zg5) this.b;
                yf5 yf5Var = (yf5) this.c;
                zg5Var.getClass();
                yf5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                zg5Var.invalidate();
                break;
            case 20:
                MediaController mediaController = (MediaController) this.b;
                tnc tncVar = (tnc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                tncVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.Y != 1 ? 1.0f : 0.2f));
                break;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                View view = (View) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                pk8 pk8Var = photoViewer.F2;
                if (pk8Var != null) {
                    pk8Var.invalidateOutline();
                    break;
                }
                break;
            case 22:
                jl8 jl8Var = (jl8) this.b;
                ((kl8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jl8Var.invalidate();
                break;
            case 23:
                hj8 hj8Var = (hj8) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((bt8) hj8Var.c).r2;
                if (!(view2 instanceof td2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((td2) view2).t2();
                    break;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (uma.o() > 0) {
                        am.Z3(profileStoriesView);
                        am.g3(new ok8(profileStoriesView, (byte) 29), 180L);
                    }
                }
                profileStoriesView.a0 = Math.max(1.0f, floatValue10);
                profileStoriesView.invalidate();
                break;
            case 25:
                TextView textView = (TextView) this.b;
                TextView textView2 = (TextView) this.c;
                textView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                textView2.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 26:
                qb9 qb9Var = (qb9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        qb9Var.t0.b(qb9Var.A0, false);
                    }
                    float f7 = (floatValue11 - 0.5f) / 0.5f;
                    qb9Var.setRotationY((1.0f - f7) * (-90.0f));
                    qb9Var.B0 = (f7 * 0.3f) + 0.7f;
                    qb9Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue11 / 0.5f;
                    qb9Var.setRotationY(90.0f * f8);
                    qb9Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    qb9Var.invalidate();
                    break;
                }
            case 27:
                jq jqVar = (jq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - jqVar.b;
                ((ye9) jqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                jqVar.b = intValue2;
                break;
            case 28:
                cf1 cf1Var = (cf1) this.b;
                hj9 hj9Var = (hj9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cf1Var.a = intValue3;
                hj9Var.b(intValue3);
                break;
            default:
                qs9 qs9Var = (qs9) this.b;
                View view3 = (View) this.c;
                qs9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
