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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 0;
        switch (this.a) {
            case 0:
                b12 b12Var = (b12) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (b12Var != null) {
                    b12Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                cg0 cg0Var = (cg0) this.b;
                cg0 cg0Var2 = (cg0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cg0Var.setScaleX(floatValue);
                cg0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !cg0Var2.getImageReceiver().A()) {
                    cg0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    break;
                }
                break;
            case 2:
                nh0 nh0Var = (nh0) this.b;
                gm1 gm1Var = (gm1) this.c;
                gm1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = nh0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gm1 gm1Var2 = (gm1) obj;
                    if (gm1Var2 != gm1Var) {
                        gm1Var2.f = (int) ((gm1Var2.g / 255.0f) * (255 - gm1Var.f));
                    }
                }
                nh0Var.invalidate();
                break;
            case 3:
                nh0 nh0Var2 = (nh0) this.b;
                bm1 bm1Var = (bm1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = nh0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    bm1 bm1Var2 = (bm1) obj2;
                    if (bm1Var2 == bm1Var) {
                        bm1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        bm1Var2.d = (int) ((1.0f - floatValue2) * bm1Var2.e);
                    }
                }
                nh0Var2.invalidate();
                break;
            case 4:
                ((px) this.b).accept(Float.valueOf(((s31) this.c).getTranslationY()));
                break;
            case 5:
                ((h62) this.b).accept(Float.valueOf(((s31) this.c).getTranslationY()));
                break;
            case 6:
                yv1 yv1Var = (yv1) this.b;
                yv1 yv1Var2 = (yv1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var2.Da = floatValue3;
                yv1Var2.fragmentView.invalidate();
                yv1Var2.E0.invalidate();
                float f = 1.0f - floatValue3;
                float M = nm.M(8.0f) * f;
                yv1Var.t1.setTranslationY(M);
                yv1Var.t1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-nm.M(8.0f)) * floatValue3;
                yv1Var2.t1.setTranslationY(f2);
                yv1Var2.t1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                yv1Var.t1.getAvatarImageView().setScaleX(f3);
                yv1Var.t1.getAvatarImageView().setScaleY(f3);
                yv1Var.t1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                yv1Var2.t1.getAvatarImageView().setScaleX(f4);
                yv1Var2.t1.getAvatarImageView().setScaleY(f4);
                yv1Var2.t1.getAvatarImageView().setAlpha(f);
                a12 a12Var = yv1Var2.f1;
                if (a12Var != null) {
                    a12Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                v22 v22Var = (v22) this.b;
                j22 j22Var = (j22) this.c;
                if (v22Var.X3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    v22Var.i3.t = floatValue4;
                    j22Var.setTranslationY(-floatValue4);
                    f22 f22Var = v22Var.d;
                    if (f22Var != null) {
                        f22Var.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                v12 v12Var = (v12) this.b;
                ((nx3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                v22 v22Var2 = v12Var.k0;
                v22Var2.l1();
                j22 j22Var2 = v22Var2.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var2.s1;
                if (j22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    break;
                }
                break;
            case 9:
                ab2 ab2Var = (ab2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ab2Var.S.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                ab2Var.S.setTranslationY(((-r5.getHeight()) / 2.0f) * f5);
                ab2Var.S.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-ab2Var.S.getHeight()) * f5);
                    i++;
                }
                break;
            case 10:
                nm1 nm1Var = (nm1) this.b;
                om1 om1Var = (om1) this.c;
                nm1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                om1Var.invalidate();
                break;
            case 11:
                b73 b73Var = (b73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    b73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                b73Var.m.o0.invalidate();
                break;
            case 12:
                ((qe3) this.b).P((kg9) this.c);
                break;
            case 13:
                yj3 yj3Var = (yj3) this.b;
                hua huaVar = (hua) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                huaVar.setAlpha(f6);
                huaVar.setTranslationY((-nm.M(5.0f)) * floatValue7);
                yj3Var.H.setAlpha(floatValue7);
                yj3Var.H.setTranslationY(nm.M(5.0f) * f6);
                break;
            case 14:
                ((cl3) this.b).M.i5((ym3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                sm4 sm4Var = (sm4) this.b;
                ((yl) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) sm4Var.d).size()) {
                    if (!ep5.b) {
                        ((View) ((ArrayList) sm4Var.d).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 16:
                me4 me4Var = (me4) this.b;
                HashSet hashSet = (HashSet) this.c;
                me4Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = me4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    he4 he4Var = (he4) obj3;
                    if (!hashSet.contains(he4Var.getTag())) {
                        he4Var.setAlpha(Math.min(1.0f, me4Var.L * 1.3f));
                    }
                }
                me4Var.requestLayout();
                break;
            case 17:
                me4 me4Var2 = (me4) this.b;
                b04 b04Var = (b04) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me4Var2.J = floatValue8;
                float C = du2.C(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < me4Var2.getChildCount()) {
                    me4Var2.getChildAt(i).setAlpha(C);
                    i++;
                }
                me4Var2.requestLayout();
                if (me4Var2.J * me4Var2.I < 1.0f) {
                    b04Var.run();
                    break;
                }
                break;
            case 18:
                ht4 ht4Var = (ht4) this.b;
                int[] iArr = (int[]) this.c;
                ht4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{ro2.f(floatValue9, iArr[0], ht4Var.h[0]), ro2.f(floatValue9, iArr[1], ht4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                ht4Var.b = linearGradient;
                linearGradient.setLocalMatrix(ht4Var.c);
                paint.setShader(ht4Var.b);
                ht4Var.a.q.put(0, paint);
                ht4Var.g.setColor(ro2.f(0.1f, ro2.f(floatValue9, iArr[1], ht4Var.h[1]), -1));
                ht4Var.f.setColor(ro2.f(0.1f, ro2.f(floatValue9, iArr[0], ht4Var.h[0]), -16777216));
                ht4Var.invalidateSelf();
                break;
            case 19:
                fi5 fi5Var = (fi5) this.b;
                lh5 lh5Var = (lh5) this.c;
                fi5Var.getClass();
                lh5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                fi5Var.invalidate();
                break;
            case 20:
                MediaController mediaController = (MediaController) this.b;
                ccf ccfVar = (ccf) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ccfVar.B0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.b0 != 1 ? 1.0f : 0.2f));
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
                il8 il8Var = photoViewer.I2;
                if (il8Var != null) {
                    il8Var.invalidateOutline();
                    break;
                }
                break;
            case 22:
                dm8 dm8Var = (dm8) this.b;
                ((em8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dm8Var.invalidate();
                break;
            case 23:
                e98 e98Var = (e98) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((xt8) e98Var.c).u2;
                if (!(view2 instanceof od2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((od2) view2).z2();
                    break;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.w0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (fna.o() > 0) {
                        nm.c4(profileStoriesView);
                        nm.i3(new qy8(profileStoriesView, (byte) 10), 180L);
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
                hc9 hc9Var = (hc9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        hc9Var.w0.b(hc9Var.D0, false);
                    }
                    float f7 = (floatValue11 - 0.5f) / 0.5f;
                    hc9Var.setRotationY((1.0f - f7) * (-90.0f));
                    hc9Var.E0 = (f7 * 0.3f) + 0.7f;
                    hc9Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue11 / 0.5f;
                    hc9Var.setRotationY(90.0f * f8);
                    hc9Var.E0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    hc9Var.invalidate();
                    break;
                }
            case 27:
                wq wqVar = (wq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - wqVar.b;
                ((kf9) wqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                wqVar.b = intValue2;
                break;
            case 28:
                hf1 hf1Var = (hf1) this.b;
                tb9 tb9Var = (tb9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                hf1Var.a = intValue3;
                tb9Var.a(intValue3);
                break;
            default:
                bt9 bt9Var = (bt9) this.b;
                View view3 = (View) this.c;
                bt9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
