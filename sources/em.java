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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ em(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 0;
        switch (this.a) {
            case 0:
                v22 v22Var = (v22) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (v22Var != null) {
                    v22Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                vg0 vg0Var = (vg0) this.b;
                vg0 vg0Var2 = (vg0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg0Var.setScaleX(floatValue);
                vg0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !vg0Var2.getImageReceiver().A()) {
                    vg0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    break;
                }
                break;
            case 2:
                gi0 gi0Var = (gi0) this.b;
                qn1 qn1Var = (qn1) this.c;
                qn1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = gi0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qn1 qn1Var2 = (qn1) obj;
                    if (qn1Var2 != qn1Var) {
                        qn1Var2.f = (int) ((qn1Var2.g / 255.0f) * (255 - qn1Var.f));
                    }
                }
                gi0Var.invalidate();
                break;
            case 3:
                gi0 gi0Var2 = (gi0) this.b;
                ln1 ln1Var = (ln1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = gi0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ln1 ln1Var2 = (ln1) obj2;
                    if (ln1Var2 == ln1Var) {
                        ln1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        ln1Var2.d = (int) ((1.0f - floatValue2) * ln1Var2.e);
                    }
                }
                gi0Var2.invalidate();
                break;
            case 4:
                ((ey) this.b).accept(Float.valueOf(((t41) this.c).getTranslationY()));
                break;
            case 5:
                ((g82) this.b).accept(Float.valueOf(((t41) this.c).getTranslationY()));
                break;
            case 6:
                qx1 qx1Var = (qx1) this.b;
                qx1 qx1Var2 = (qx1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx1Var2.Da = floatValue3;
                qx1Var2.fragmentView.invalidate();
                qx1Var2.E0.invalidate();
                float f = 1.0f - floatValue3;
                float M = an.M(8.0f) * f;
                qx1Var.t1.setTranslationY(M);
                qx1Var.t1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-an.M(8.0f)) * floatValue3;
                qx1Var2.t1.setTranslationY(f2);
                qx1Var2.t1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                qx1Var.t1.getAvatarImageView().setScaleX(f3);
                qx1Var.t1.getAvatarImageView().setScaleY(f3);
                qx1Var.t1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                qx1Var2.t1.getAvatarImageView().setScaleX(f4);
                qx1Var2.t1.getAvatarImageView().setScaleY(f4);
                qx1Var2.t1.getAvatarImageView().setAlpha(f);
                u22 u22Var = qx1Var2.f1;
                if (u22Var != null) {
                    u22Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                s42 s42Var = (s42) this.b;
                g42 g42Var = (g42) this.c;
                if (s42Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    s42Var.i3.t = floatValue4;
                    g42Var.setTranslationY(-floatValue4);
                    b42 b42Var = s42Var.d;
                    if (b42Var != null) {
                        b42Var.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                p32 p32Var = (p32) this.b;
                ((n04) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                s42 s42Var2 = p32Var.k0;
                s42Var2.l1();
                g42 g42Var2 = s42Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var2.s1;
                if (g42Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    break;
                }
                break;
            case 9:
                bd2 bd2Var = (bd2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bd2Var.S.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                bd2Var.S.setTranslationY(((-r5.getHeight()) / 2.0f) * f5);
                bd2Var.S.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-bd2Var.S.getHeight()) * f5);
                    i++;
                }
                break;
            case 10:
                xn1 xn1Var = (xn1) this.b;
                yn1 yn1Var = (yn1) this.c;
                xn1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn1Var.invalidate();
                break;
            case 11:
                w93 w93Var = (w93) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    w93.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                w93Var.m.o0.invalidate();
                break;
            case 12:
                ((kh3) this.b).P((qo9) this.c);
                break;
            case 13:
                vm3 vm3Var = (vm3) this.b;
                j4b j4bVar = (j4b) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                j4bVar.setAlpha(f6);
                j4bVar.setTranslationY((-an.M(5.0f)) * floatValue7);
                vm3Var.H.setAlpha(floatValue7);
                vm3Var.H.setTranslationY(an.M(5.0f) * f6);
                break;
            case 14:
                ((zn3) this.b).M.i5((xp3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                lq4 lq4Var = (lq4) this.b;
                ((lm) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) lq4Var.c).size()) {
                    if (!ru5.b) {
                        ((View) ((ArrayList) lq4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 16:
                ei4 ei4Var = (ei4) this.b;
                HashSet hashSet = (HashSet) this.c;
                ei4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = ei4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    zh4 zh4Var = (zh4) obj3;
                    if (!hashSet.contains(zh4Var.getTag())) {
                        zh4Var.setAlpha(Math.min(1.0f, ei4Var.L * 1.3f));
                    }
                }
                ei4Var.requestLayout();
                break;
            case 17:
                ei4 ei4Var2 = (ei4) this.b;
                d34 d34Var = (d34) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ei4Var2.J = floatValue8;
                float C = rw2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < ei4Var2.getChildCount()) {
                    ei4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                ei4Var2.requestLayout();
                if (ei4Var2.J * ei4Var2.I < 1.0f) {
                    d34Var.run();
                    break;
                }
                break;
            case 18:
                fx4 fx4Var = (fx4) this.b;
                int[] iArr = (int[]) this.c;
                fx4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{fr2.f(floatValue9, iArr[0], fx4Var.h[0]), fr2.f(floatValue9, iArr[1], fx4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                fx4Var.b = linearGradient;
                linearGradient.setLocalMatrix(fx4Var.c);
                paint.setShader(fx4Var.b);
                fx4Var.a.q.put(0, paint);
                fx4Var.g.setColor(fr2.f(0.1f, fr2.f(floatValue9, iArr[1], fx4Var.h[1]), -1));
                fx4Var.f.setColor(fr2.f(0.1f, fr2.f(floatValue9, iArr[0], fx4Var.h[0]), -16777216));
                fx4Var.invalidateSelf();
                break;
            case 19:
                on5 on5Var = (on5) this.b;
                nm5 nm5Var = (nm5) this.c;
                on5Var.getClass();
                nm5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                on5Var.invalidate();
                break;
            case 20:
                MediaController mediaController = (MediaController) this.b;
                cke ckeVar = (cke) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ckeVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.b0 != 1 ? 1.0f : 0.2f));
                break;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                View view = (View) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.invalidateOutline();
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                ts8 ts8Var = photoViewer.I2;
                if (ts8Var != null) {
                    ts8Var.invalidateOutline();
                    break;
                }
                break;
            case 22:
                nt8 nt8Var = (nt8) this.b;
                ((ot8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nt8Var.invalidate();
                break;
            case 23:
                ag8 ag8Var = (ag8) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((j19) ag8Var.c).u2;
                if (!(view2 instanceof vf2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((vf2) view2).z2();
                    break;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.w0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (pwa.o() > 0) {
                        an.c4(profileStoriesView);
                        an.i3(new e89(profileStoriesView, (byte) 7), 180L);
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
                ik9 ik9Var = (ik9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        ik9Var.w0.b(ik9Var.D0, false);
                    }
                    float f7 = (floatValue11 - 0.5f) / 0.5f;
                    ik9Var.setRotationY((1.0f - f7) * (-90.0f));
                    ik9Var.E0 = (f7 * 0.3f) + 0.7f;
                    ik9Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue11 / 0.5f;
                    ik9Var.setRotationY(90.0f * f8);
                    ik9Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    ik9Var.invalidate();
                    break;
                }
            case 27:
                jr jrVar = (jr) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - jrVar.b;
                ((pn9) jrVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                jrVar.b = intValue2;
                break;
            case 28:
                pg1 pg1Var = (pg1) this.b;
                uj9 uj9Var = (uj9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                pg1Var.a = intValue3;
                uj9Var.a(intValue3);
                break;
            default:
                j1a j1aVar = (j1a) this.b;
                View view3 = (View) this.c;
                j1aVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
