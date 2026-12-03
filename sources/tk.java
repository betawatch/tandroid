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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tk implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 0;
        switch (this.a) {
            case 0:
                z02 z02Var = (z02) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (z02Var != null) {
                    z02Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                bf0 bf0Var = (bf0) this.b;
                bf0 bf0Var2 = (bf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf0Var.setScaleX(floatValue);
                bf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !bf0Var2.getImageReceiver().B()) {
                    bf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    break;
                }
                break;
            case 2:
                ng0 ng0Var = (ng0) this.b;
                tl1 tl1Var = (tl1) this.c;
                tl1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = ng0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tl1 tl1Var2 = (tl1) obj;
                    if (tl1Var2 != tl1Var) {
                        tl1Var2.f = (int) ((tl1Var2.g / 255.0f) * (255 - tl1Var.f));
                    }
                }
                ng0Var.invalidate();
                break;
            case 3:
                ng0 ng0Var2 = (ng0) this.b;
                ol1 ol1Var = (ol1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = ng0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ol1 ol1Var2 = (ol1) obj2;
                    if (ol1Var2 == ol1Var) {
                        ol1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        ol1Var2.d = (int) ((1.0f - floatValue2) * ol1Var2.e);
                    }
                }
                ng0Var2.invalidate();
                break;
            case 4:
                ((tw) this.b).accept(Float.valueOf(((y21) this.c).getTranslationY()));
                break;
            case 5:
                ((k62) this.b).accept(Float.valueOf(((y21) this.c).getTranslationY()));
                break;
            case 6:
                cw1 cw1Var = (cw1) this.b;
                cw1 cw1Var2 = (cw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var2.ta = floatValue3;
                cw1Var2.fragmentView.invalidate();
                cw1Var2.A0.invalidate();
                float f = 1.0f - floatValue3;
                float M = pl.M(8.0f) * f;
                cw1Var.p1.setTranslationY(M);
                cw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-pl.M(8.0f)) * floatValue3;
                cw1Var2.p1.setTranslationY(f2);
                cw1Var2.p1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                cw1Var.p1.getAvatarImageView().setScaleX(f3);
                cw1Var.p1.getAvatarImageView().setScaleY(f3);
                cw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                cw1Var2.p1.getAvatarImageView().setScaleX(f4);
                cw1Var2.p1.getAvatarImageView().setScaleY(f4);
                cw1Var2.p1.getAvatarImageView().setAlpha(f);
                y02 y02Var = cw1Var2.b1;
                if (y02Var != null) {
                    y02Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                x22 x22Var = (x22) this.b;
                l22 l22Var = (l22) this.c;
                if (x22Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    x22Var.f3.t = floatValue4;
                    l22Var.setTranslationY(-floatValue4);
                    g22 g22Var = x22Var.d;
                    if (g22Var != null) {
                        g22Var.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                u12 u12Var = (u12) this.b;
                ((aw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                x22 x22Var2 = u12Var.h0;
                x22Var2.l1();
                l22 l22Var2 = x22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var2.p1;
                if (l22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.t();
                    break;
                }
                break;
            case 9:
                va2 va2Var = (va2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                va2Var.O.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                va2Var.O.setTranslationY(((-r5.getHeight()) / 2.0f) * f5);
                va2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-va2Var.O.getHeight()) * f5);
                    i++;
                }
                break;
            case 10:
                em1 em1Var = (em1) this.b;
                fm1 fm1Var = (fm1) this.c;
                em1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fm1Var.invalidate();
                break;
            case 11:
                e73 e73Var = (e73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    e73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                e73Var.m.l0.invalidate();
                break;
            case 12:
                ((zd3) this.b).P((pd9) this.c);
                break;
            case 13:
                ni3 ni3Var = (ni3) this.b;
                ura uraVar = (ura) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                uraVar.setAlpha(f6);
                uraVar.setTranslationY((-pl.M(5.0f)) * floatValue7);
                ni3Var.E.setAlpha(floatValue7);
                ni3Var.E.setTranslationY(pl.M(5.0f) * f6);
                break;
            case 14:
                ((tj3) this.b).M.a5((rl3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                qk4 qk4Var = (qk4) this.b;
                ((al) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) qk4Var.c).size()) {
                    if (!nm5.b) {
                        ((View) ((ArrayList) qk4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 16:
                ir4 ir4Var = (ir4) this.b;
                int[] iArr = (int[]) this.c;
                ir4Var.getClass();
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{mo2.f(floatValue8, iArr[0], ir4Var.h[0]), mo2.f(floatValue8, iArr[1], ir4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                ir4Var.b = linearGradient;
                linearGradient.setLocalMatrix(ir4Var.c);
                paint.setShader(ir4Var.b);
                ir4Var.a.r.put(0, paint);
                ir4Var.g.setColor(mo2.f(0.1f, mo2.f(floatValue8, iArr[1], ir4Var.h[1]), -1));
                ir4Var.f.setColor(mo2.f(0.1f, mo2.f(floatValue8, iArr[0], ir4Var.h[0]), -16777216));
                ir4Var.invalidateSelf();
                break;
            case 17:
                if5 if5Var = (if5) this.b;
                ge5 ge5Var = (ge5) this.c;
                if5Var.getClass();
                ge5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if5Var.invalidate();
                break;
            case 18:
                MediaController mediaController = (MediaController) this.b;
                mlc mlcVar = (mlc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                mlcVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.Y != 1 ? 1.0f : 0.2f));
                break;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                View view = (View) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                ci8 ci8Var = photoViewer.F2;
                if (ci8Var != null) {
                    ci8Var.invalidateOutline();
                    break;
                }
                break;
            case 20:
                wi8 wi8Var = (wi8) this.b;
                ((xi8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi8Var.invalidate();
                break;
            case 21:
                aj8 aj8Var = (aj8) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((qq8) aj8Var.c).r2;
                if (!(view2 instanceof md2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((md2) view2).r2();
                    break;
                }
            case 22:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue9 > 0.2f) {
                    zArr[0] = true;
                    if (mka.o() > 0) {
                        pl.Y3(profileStoriesView);
                        pl.f3(new rj8(profileStoriesView, (byte) 22), 180L);
                    }
                }
                profileStoriesView.a0 = Math.max(1.0f, floatValue9);
                profileStoriesView.invalidate();
                break;
            case 23:
                TextView textView = (TextView) this.b;
                TextView textView2 = (TextView) this.c;
                textView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                textView2.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 24:
                c99 c99Var = (c99) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue10 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        c99Var.t0.b(c99Var.A0, false);
                    }
                    float f7 = (floatValue10 - 0.5f) / 0.5f;
                    c99Var.setRotationY((1.0f - f7) * (-90.0f));
                    c99Var.B0 = (f7 * 0.3f) + 0.7f;
                    c99Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue10 / 0.5f;
                    c99Var.setRotationY(90.0f * f8);
                    c99Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    c99Var.invalidate();
                    break;
                }
            case 25:
                xp xpVar = (xp) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - xpVar.b;
                ((mc9) xpVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                xpVar.b = intValue2;
                break;
            case 26:
                te1 te1Var = (te1) this.b;
                jk9 jk9Var = (jk9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                te1Var.a = intValue3;
                jk9Var.d(intValue3);
                break;
            case 27:
                nq9 nq9Var = (nq9) this.b;
                View view3 = (View) this.c;
                nq9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 28:
                wab wabVar = (wab) this.b;
                d75[] d75VarArr = (d75[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < d75VarArr.length) {
                    wabVar.c[i] = (wabVar.d[i] * floatValue11) + ((1.0f - floatValue11) * wabVar.e[i]);
                    i++;
                }
                wabVar.invalidate();
                break;
            default:
                glb glbVar = (glb) this.b;
                flb flbVar = (flb) this.c;
                glbVar.getClass();
                flbVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                glbVar.i();
                break;
        }
    }
}
