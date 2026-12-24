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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ?? r7 = 0;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                x02 x02Var = (x02) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (x02Var != null) {
                    x02Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                mf0 mf0Var = (mf0) this.b;
                mf0 mf0Var2 = (mf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mf0Var.setScaleX(floatValue);
                mf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !mf0Var2.getImageReceiver().A()) {
                    mf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    break;
                }
                break;
            case 2:
                xg0 xg0Var = (xg0) this.b;
                am1 am1Var = (am1) this.c;
                am1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ?? r3 = xg0Var.b;
                int size = r3.size();
                while (r7 < size) {
                    Object obj = r3.get(r7);
                    r7++;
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
                ArrayList arrayList = xg0Var2.c;
                int size2 = arrayList.size();
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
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
                ((dx) this.b).accept(Float.valueOf(((f31) this.c).getTranslationY()));
                break;
            case 5:
                ((j62) this.b).accept(Float.valueOf(((f31) this.c).getTranslationY()));
                break;
            case 6:
                zv1 zv1Var = (zv1) this.b;
                zv1 zv1Var2 = (zv1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var2.ya = floatValue3;
                zv1Var2.fragmentView.invalidate();
                zv1Var2.B0.invalidate();
                float f = 1.0f - floatValue3;
                float M = bm.M(8.0f) * f;
                zv1Var.q1.setTranslationY(M);
                zv1Var.q1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-bm.M(8.0f)) * floatValue3;
                zv1Var2.q1.setTranslationY(f2);
                zv1Var2.q1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                zv1Var.q1.getAvatarImageView().setScaleX(f3);
                zv1Var.q1.getAvatarImageView().setScaleY(f3);
                zv1Var.q1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                zv1Var2.q1.getAvatarImageView().setScaleX(f4);
                zv1Var2.q1.getAvatarImageView().setScaleY(f4);
                zv1Var2.q1.getAvatarImageView().setAlpha(f);
                w02 w02Var = zv1Var2.c1;
                if (w02Var != null) {
                    w02Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                u22 u22Var = (u22) this.b;
                i22 i22Var = (i22) this.c;
                if (u22Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    u22Var.f3.t = floatValue4;
                    i22Var.setTranslationY(-floatValue4);
                    d22 d22Var = u22Var.d;
                    if (d22Var != null) {
                        d22Var.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                r12 r12Var = (r12) this.b;
                ((zw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                u22 u22Var2 = r12Var.h0;
                u22Var2.l1();
                i22 i22Var2 = u22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var2.p1;
                if (i22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    break;
                }
                break;
            case 9:
                eb2 eb2Var = (eb2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eb2Var.P.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                eb2Var.P.setTranslationY(((-r5.getHeight()) / 2.0f) * f5);
                eb2Var.P.setScaleY((floatValue5 * 0.8f) + 0.2f);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((View) arrayList2.get(i3)).setTranslationY((-eb2Var.P.getHeight()) * f5);
                }
                break;
            case 10:
                hm1 hm1Var = (hm1) this.b;
                im1 im1Var = (im1) this.c;
                hm1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im1Var.invalidate();
                break;
            case 11:
                u73 u73Var = (u73) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    u73.g((View) arrayList3.get(i4), floatValue6);
                }
                u73Var.m.l0.invalidate();
                break;
            case 12:
                ((qe3) this.b).P((cj9) this.c);
                break;
            case 13:
                jj3 jj3Var = (jj3) this.b;
                xxa xxaVar = (xxa) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                xxaVar.setAlpha(f6);
                xxaVar.setTranslationY((-bm.M(5.0f)) * floatValue7);
                jj3Var.E.setAlpha(floatValue7);
                jj3Var.E.setTranslationY(bm.M(5.0f) * f6);
                break;
            case 14:
                ((ok3) this.b).M.b5((nm3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                sl4 sl4Var = (sl4) this.b;
                ((ml) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                for (int i5 = 0; i5 < ((ArrayList) sl4Var.c).size(); i5++) {
                    if (!op5.b) {
                        ((View) ((ArrayList) sl4Var.c).get(i5)).invalidate();
                    }
                }
                break;
            case 16:
                sd4 sd4Var = (sd4) this.b;
                HashSet hashSet = (HashSet) this.c;
                sd4Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList4 = sd4Var.d;
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj3 = arrayList4.get(i);
                    i++;
                    nd4 nd4Var = (nd4) obj3;
                    if (!hashSet.contains(nd4Var.getTag())) {
                        nd4Var.setAlpha(Math.min(1.0f, sd4Var.I * 1.3f));
                    }
                }
                sd4Var.requestLayout();
                break;
            case 17:
                sd4 sd4Var2 = (sd4) this.b;
                z24 z24Var = (z24) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd4Var2.G = floatValue8;
                float B = xu2.B(floatValue8, 0.35f, 0.65f, 0.0f);
                for (int i6 = 0; i6 < sd4Var2.getChildCount(); i6++) {
                    sd4Var2.getChildAt(i6).setAlpha(B);
                }
                sd4Var2.requestLayout();
                if (sd4Var2.G * sd4Var2.F < 1.0f) {
                    z24Var.run();
                    break;
                }
                break;
            case 18:
                ms4 ms4Var = (ms4) this.b;
                int[] iArr = (int[]) this.c;
                ms4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{fp2.f(floatValue9, iArr[0], ms4Var.h[0]), fp2.f(floatValue9, iArr[1], ms4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                ms4Var.b = linearGradient;
                linearGradient.setLocalMatrix(ms4Var.c);
                paint.setShader(ms4Var.b);
                ms4Var.a.q.put(0, paint);
                ms4Var.g.setColor(fp2.f(0.1f, fp2.f(floatValue9, iArr[1], ms4Var.h[1]), -1));
                ms4Var.f.setColor(fp2.f(0.1f, fp2.f(floatValue9, iArr[0], ms4Var.h[0]), -16777216));
                ms4Var.invalidateSelf();
                break;
            case 19:
                ki5 ki5Var = (ki5) this.b;
                jh5 jh5Var = (jh5) this.c;
                ki5Var.getClass();
                jh5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ki5Var.invalidate();
                break;
            case 20:
                MediaController mediaController = (MediaController) this.b;
                ctc ctcVar = (ctc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                ctcVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.Y != 1 ? 1.0f : 0.2f));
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
                ln8 ln8Var = photoViewer.F2;
                if (ln8Var != null) {
                    ln8Var.invalidateOutline();
                    break;
                }
                break;
            case 22:
                fo8 fo8Var = (fo8) this.b;
                ((go8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fo8Var.invalidate();
                break;
            case 23:
                sa8 sa8Var = (sa8) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((yv8) sa8Var.c).r2;
                if (view2 instanceof yd2) {
                    ((yd2) view2).y2();
                    break;
                } else {
                    view2.invalidate();
                    break;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i7 = ProfileStoriesView.t0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (hqa.o() > 0) {
                        bm.b4(profileStoriesView);
                        bm.h3(new j69(profileStoriesView, r7), 180L);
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
                te9 te9Var = (te9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f7 = floatValue11 / 0.5f;
                    te9Var.setRotationY(90.0f * f7);
                    te9Var.B0 = ((1.0f - f7) * 0.3f) + 0.7f;
                    te9Var.invalidate();
                    break;
                } else {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        te9Var.t0.b(te9Var.A0, false);
                    }
                    float f8 = (floatValue11 - 0.5f) / 0.5f;
                    te9Var.setRotationY((1.0f - f8) * (-90.0f));
                    te9Var.B0 = (f8 * 0.3f) + 0.7f;
                    te9Var.invalidate();
                    break;
                }
            case 27:
                kq kqVar = (kq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i8 = intValue2 - kqVar.b;
                ((bi9) kqVar.d).scrollBy(0, i8);
                iArr2[0] = iArr2[0] + i8;
                kqVar.b = intValue2;
                break;
            case 28:
                cf1 cf1Var = (cf1) this.b;
                gh9 gh9Var = (gh9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cf1Var.a = intValue3;
                gh9Var.a(intValue3);
                break;
            default:
                wv9 wv9Var = (wv9) this.b;
                View view3 = (View) this.c;
                wv9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
