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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                l02 l02Var = (l02) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (l02Var != null) {
                    l02Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                ne0 ne0Var = (ne0) this.b;
                ne0 ne0Var2 = (ne0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne0Var.setScaleX(floatValue);
                ne0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !ne0Var2.getImageReceiver().B()) {
                    ne0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    break;
                }
                break;
            case 2:
                zf0 zf0Var = (zf0) this.b;
                fl1 fl1Var = (fl1) this.c;
                fl1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = zf0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fl1 fl1Var2 = (fl1) obj;
                    if (fl1Var2 != fl1Var) {
                        fl1Var2.f = (int) ((fl1Var2.g / 255.0f) * (255 - fl1Var.f));
                    }
                }
                zf0Var.invalidate();
                break;
            case 3:
                zf0 zf0Var2 = (zf0) this.b;
                al1 al1Var = (al1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = zf0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    al1 al1Var2 = (al1) obj2;
                    if (al1Var2 == al1Var) {
                        al1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        al1Var2.d = (int) ((1.0f - floatValue2) * al1Var2.e);
                    }
                }
                zf0Var2.invalidate();
                break;
            case 4:
                ((fw) this.b).accept(Float.valueOf(((l21) this.c).getTranslationY()));
                break;
            case 5:
                ((w52) this.b).accept(Float.valueOf(((l21) this.c).getTranslationY()));
                break;
            case 6:
                ov1 ov1Var = (ov1) this.b;
                ov1 ov1Var2 = (ov1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var2.ta = floatValue3;
                ov1Var2.fragmentView.invalidate();
                ov1Var2.A0.invalidate();
                float f = 1.0f - floatValue3;
                float M = gl.M(8.0f) * f;
                ov1Var.p1.setTranslationY(M);
                ov1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-gl.M(8.0f)) * floatValue3;
                ov1Var2.p1.setTranslationY(f2);
                ov1Var2.p1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                ov1Var.p1.getAvatarImageView().setScaleX(f3);
                ov1Var.p1.getAvatarImageView().setScaleY(f3);
                ov1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                ov1Var2.p1.getAvatarImageView().setScaleX(f4);
                ov1Var2.p1.getAvatarImageView().setScaleY(f4);
                ov1Var2.p1.getAvatarImageView().setAlpha(f);
                k02 k02Var = ov1Var2.b1;
                if (k02Var != null) {
                    k02Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                j22 j22Var = (j22) this.b;
                x12 x12Var = (x12) this.c;
                if (j22Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    j22Var.f3.t = floatValue4;
                    x12Var.setTranslationY(-floatValue4);
                    s12 s12Var = j22Var.d;
                    if (s12Var != null) {
                        s12Var.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                g12 g12Var = (g12) this.b;
                ((gv3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                j22 j22Var2 = g12Var.h0;
                j22Var2.l1();
                x12 x12Var2 = j22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var2.p1;
                if (x12Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.t();
                    break;
                }
                break;
            case 9:
                ha2 ha2Var = (ha2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ha2Var.O.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                ha2Var.O.setTranslationY(((-r5.getHeight()) / 2.0f) * f5);
                ha2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-ha2Var.O.getHeight()) * f5);
                    i++;
                }
                break;
            case 10:
                ql1 ql1Var = (ql1) this.b;
                rl1 rl1Var = (rl1) this.c;
                ql1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl1Var.invalidate();
                break;
            case 11:
                k63 k63Var = (k63) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    k63.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                k63Var.m.l0.invalidate();
                break;
            case 12:
                ((fd3) this.b).P((yc9) this.c);
                break;
            case 13:
                th3 th3Var = (th3) this.b;
                dra draVar = (dra) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                draVar.setAlpha(f6);
                draVar.setTranslationY((-gl.M(5.0f)) * floatValue7);
                th3Var.E.setAlpha(floatValue7);
                th3Var.E.setTranslationY(gl.M(5.0f) * f6);
                break;
            case 14:
                ((zi3) this.b).M.Z4((xk3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                wj4 wj4Var = (wj4) this.b;
                ((rk) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) wj4Var.c).size()) {
                    if (!sl5.b) {
                        ((View) ((ArrayList) wj4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 16:
                oq4 oq4Var = (oq4) this.b;
                int[] iArr = (int[]) this.c;
                oq4Var.getClass();
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{yn2.f(floatValue8, iArr[0], oq4Var.h[0]), yn2.f(floatValue8, iArr[1], oq4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                oq4Var.b = linearGradient;
                linearGradient.setLocalMatrix(oq4Var.c);
                paint.setShader(oq4Var.b);
                oq4Var.a.r.put(0, paint);
                oq4Var.g.setColor(yn2.f(0.1f, yn2.f(floatValue8, iArr[1], oq4Var.h[1]), -1));
                oq4Var.f.setColor(yn2.f(0.1f, yn2.f(floatValue8, iArr[0], oq4Var.h[0]), -16777216));
                oq4Var.invalidateSelf();
                break;
            case 17:
                ne5 ne5Var = (ne5) this.b;
                ld5 ld5Var = (ld5) this.c;
                ne5Var.getClass();
                ld5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ne5Var.invalidate();
                break;
            case 18:
                MediaController mediaController = (MediaController) this.b;
                okc okcVar = (okc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                okcVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.Y != 1 ? 1.0f : 0.2f));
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
                lh8 lh8Var = photoViewer.F2;
                if (lh8Var != null) {
                    lh8Var.invalidateOutline();
                    break;
                }
                break;
            case 20:
                fi8 fi8Var = (fi8) this.b;
                ((gi8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi8Var.invalidate();
                break;
            case 21:
                ji8 ji8Var = (ji8) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((aq8) ji8Var.c).r2;
                if (!(view2 instanceof yc2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((yc2) view2).r2();
                    break;
                }
            case 22:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue9 > 0.2f) {
                    zArr[0] = true;
                    if (vja.o() > 0) {
                        gl.X3(profileStoriesView);
                        gl.e3(new dl8(profileStoriesView, (byte) 20), 180L);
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
                j89 j89Var = (j89) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue10 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        j89Var.t0.b(j89Var.A0, false);
                    }
                    float f7 = (floatValue10 - 0.5f) / 0.5f;
                    j89Var.setRotationY((1.0f - f7) * (-90.0f));
                    j89Var.B0 = (f7 * 0.3f) + 0.7f;
                    j89Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue10 / 0.5f;
                    j89Var.setRotationY(90.0f * f8);
                    j89Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    j89Var.invalidate();
                    break;
                }
            case 25:
                jp jpVar = (jp) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - jpVar.b;
                ((tb9) jpVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                jpVar.b = intValue2;
                break;
            case 26:
                ge1 ge1Var = (ge1) this.b;
                fg9 fg9Var = (fg9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ge1Var.a = intValue3;
                fg9Var.d(intValue3);
                break;
            case 27:
                vp9 vp9Var = (vp9) this.b;
                View view3 = (View) this.c;
                vp9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 28:
                cab cabVar = (cab) this.b;
                i65[] i65VarArr = (i65[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < i65VarArr.length) {
                    cabVar.c[i] = (cabVar.d[i] * floatValue11) + ((1.0f - floatValue11) * cabVar.e[i]);
                    i++;
                }
                cabVar.invalidate();
                break;
            default:
                mkb mkbVar = (mkb) this.b;
                lkb lkbVar = (lkb) this.c;
                mkbVar.getClass();
                lkbVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkbVar.i();
                break;
        }
    }
}
