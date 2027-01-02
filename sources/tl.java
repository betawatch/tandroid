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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 0;
        switch (this.a) {
            case 0:
                lz1 lz1Var = (lz1) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (lz1Var != null) {
                    lz1Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                vf0 vf0Var = (vf0) this.b;
                vf0 vf0Var2 = (vf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf0Var.setScaleX(floatValue);
                vf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !vf0Var2.getImageReceiver().A()) {
                    vf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    break;
                }
                break;
            case 2:
                gh0 gh0Var = (gh0) this.b;
                hl1 hl1Var = (hl1) this.c;
                hl1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = gh0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hl1 hl1Var2 = (hl1) obj;
                    if (hl1Var2 != hl1Var) {
                        hl1Var2.f = (int) ((hl1Var2.g / 255.0f) * (255 - hl1Var.f));
                    }
                }
                gh0Var.invalidate();
                break;
            case 3:
                gh0 gh0Var2 = (gh0) this.b;
                cl1 cl1Var = (cl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = gh0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    cl1 cl1Var2 = (cl1) obj2;
                    if (cl1Var2 == cl1Var) {
                        cl1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        cl1Var2.d = (int) ((1.0f - floatValue2) * cl1Var2.e);
                    }
                }
                gh0Var2.invalidate();
                break;
            case 4:
                ((lx) this.b).accept(Float.valueOf(((c31) this.c).getTranslationY()));
                break;
            case 5:
                ((r42) this.b).accept(Float.valueOf(((c31) this.c).getTranslationY()));
                break;
            case 6:
                ku1 ku1Var = (ku1) this.b;
                ku1 ku1Var2 = (ku1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku1Var2.Da = floatValue3;
                ku1Var2.fragmentView.invalidate();
                ku1Var2.E0.invalidate();
                float f = 1.0f - floatValue3;
                float M = pm.M(8.0f) * f;
                ku1Var.t1.setTranslationY(M);
                ku1Var.t1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-pm.M(8.0f)) * floatValue3;
                ku1Var2.t1.setTranslationY(f2);
                ku1Var2.t1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                ku1Var.t1.getAvatarImageView().setScaleX(f3);
                ku1Var.t1.getAvatarImageView().setScaleY(f3);
                ku1Var.t1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                ku1Var2.t1.getAvatarImageView().setScaleX(f4);
                ku1Var2.t1.getAvatarImageView().setScaleY(f4);
                ku1Var2.t1.getAvatarImageView().setAlpha(f);
                kz1 kz1Var = ku1Var2.f1;
                if (kz1Var != null) {
                    kz1Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                f12 f12Var = (f12) this.b;
                t02 t02Var = (t02) this.c;
                if (f12Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    f12Var.i3.t = floatValue4;
                    t02Var.setTranslationY(-floatValue4);
                    p02 p02Var = f12Var.d;
                    if (p02Var != null) {
                        p02Var.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                f02 f02Var = (f02) this.b;
                ((ou3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                f12 f12Var2 = (f12) f02Var.l0;
                f12Var2.l1();
                t02 t02Var2 = f12Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var2.s1;
                if (t02Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    break;
                }
                break;
            case 9:
                b92 b92Var = (b92) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b92Var.S.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                b92Var.S.setTranslationY(((-r5.getHeight()) / 2.0f) * f5);
                b92Var.S.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-b92Var.S.getHeight()) * f5);
                    i++;
                }
                break;
            case 10:
                ol1 ol1Var = (ol1) this.b;
                pl1 pl1Var = (pl1) this.c;
                ol1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pl1Var.invalidate();
                break;
            case 11:
                j43 j43Var = (j43) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    j43.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                j43Var.m.o0.invalidate();
                break;
            case 12:
                ((wb3) this.b).P((z89) this.c);
                break;
            case 13:
                fh3 fh3Var = (fh3) this.b;
                nka nkaVar = (nka) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                nkaVar.setAlpha(f6);
                nkaVar.setTranslationY((-pm.M(5.0f)) * floatValue7);
                fh3Var.H.setAlpha(floatValue7);
                fh3Var.H.setTranslationY(pm.M(5.0f) * f6);
                break;
            case 14:
                ((ji3) this.b).M.j5((ck3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                mi4 mi4Var = (mi4) this.b;
                ((am) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) mi4Var.d).size()) {
                    if (!ek5.b) {
                        ((View) ((ArrayList) mi4Var.d).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 16:
                ta4 ta4Var = (ta4) this.b;
                HashSet hashSet = (HashSet) this.c;
                ta4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = ta4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    oa4 oa4Var = (oa4) obj3;
                    if (!hashSet.contains(oa4Var.getTag())) {
                        oa4Var.setAlpha(Math.min(1.0f, ta4Var.L * 1.3f));
                    }
                }
                ta4Var.requestLayout();
                break;
            case 17:
                ta4 ta4Var2 = (ta4) this.b;
                yw3 yw3Var = (yw3) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ta4Var2.J = floatValue8;
                float C = sr2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < ta4Var2.getChildCount()) {
                    ta4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                ta4Var2.requestLayout();
                if (ta4Var2.J * ta4Var2.I < 1.0f) {
                    yw3Var.run();
                    break;
                }
                break;
            case 18:
                ap4 ap4Var = (ap4) this.b;
                int[] iArr = (int[]) this.c;
                ap4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{im2.f(floatValue9, iArr[0], ap4Var.h[0]), im2.f(floatValue9, iArr[1], ap4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                ap4Var.b = linearGradient;
                linearGradient.setLocalMatrix(ap4Var.c);
                paint.setShader(ap4Var.b);
                ap4Var.a.q.put(0, paint);
                ap4Var.g.setColor(im2.f(0.1f, im2.f(floatValue9, iArr[1], ap4Var.h[1]), -1));
                ap4Var.f.setColor(im2.f(0.1f, im2.f(floatValue9, iArr[0], ap4Var.h[0]), -16777216));
                ap4Var.invalidateSelf();
                break;
            case 19:
                nd5 nd5Var = (nd5) this.b;
                uc5 uc5Var = (uc5) this.c;
                nd5Var.getClass();
                uc5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                nd5Var.invalidate();
                break;
            case 20:
                MediaController mediaController = (MediaController) this.b;
                aof aofVar = (aof) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                aofVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.b0 != 1 ? 1.0f : 0.2f));
                break;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                View view = (View) this.c;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.invalidateOutline();
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                lf8 lf8Var = photoViewer.I2;
                if (lf8Var != null) {
                    lf8Var.invalidateOutline();
                    break;
                }
                break;
            case 22:
                hg8 hg8Var = (hg8) this.b;
                ((ig8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hg8Var.invalidate();
                break;
            case 23:
                t38 t38Var = (t38) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((sn8) t38Var.c).u2;
                if (!(view2 instanceof nb2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((nb2) view2).B2();
                    break;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.w0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (yda.o() > 0) {
                        pm.c4(profileStoriesView);
                        pm.i3(new xs8(profileStoriesView, (byte) 8), 180L);
                    }
                }
                profileStoriesView.d0 = Math.max(1.0f, floatValue10);
                profileStoriesView.invalidate();
                break;
            case 25:
                TextView textView = (TextView) this.b;
                TextView textView2 = (TextView) this.c;
                textView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                textView2.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 26:
                a59 a59Var = (a59) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        a59Var.w0.b(a59Var.D0, false);
                    }
                    float f7 = (floatValue11 - 0.5f) / 0.5f;
                    a59Var.setRotationY((1.0f - f7) * (-90.0f));
                    a59Var.E0 = (f7 * 0.3f) + 0.7f;
                    a59Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue11 / 0.5f;
                    a59Var.setRotationY(90.0f * f8);
                    a59Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    a59Var.invalidate();
                    break;
                }
            case 27:
                yq yqVar = (yq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - yqVar.b;
                ((a89) yqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                yqVar.b = intValue2;
                break;
            case 28:
                ne1 ne1Var = (ne1) this.b;
                jx8 jx8Var = (jx8) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ne1Var.a = intValue3;
                jx8Var.a(intValue3);
                break;
            default:
                wk9 wk9Var = (wk9) this.b;
                View view3 = (View) this.c;
                wk9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
