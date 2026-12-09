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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                h12 h12Var = (h12) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (h12Var != null) {
                    h12Var.b.d.invalidate();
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
                dm1 dm1Var = (dm1) this.c;
                dm1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = xg0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dm1 dm1Var2 = (dm1) obj;
                    if (dm1Var2 != dm1Var) {
                        dm1Var2.f = (int) ((dm1Var2.g / 255.0f) * (255 - dm1Var.f));
                    }
                }
                xg0Var.invalidate();
                break;
            case 3:
                xg0 xg0Var2 = (xg0) this.b;
                yl1 yl1Var = (yl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = xg0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    yl1 yl1Var2 = (yl1) obj2;
                    if (yl1Var2 == yl1Var) {
                        yl1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        yl1Var2.d = (int) ((1.0f - floatValue2) * yl1Var2.e);
                    }
                }
                xg0Var2.invalidate();
                break;
            case 4:
                ((dx) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                break;
            case 5:
                ((s62) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                break;
            case 6:
                kw1 kw1Var = (kw1) this.b;
                kw1 kw1Var2 = (kw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var2.ta = floatValue3;
                kw1Var2.fragmentView.invalidate();
                kw1Var2.A0.invalidate();
                float f = 1.0f - floatValue3;
                float M = bm.M(8.0f) * f;
                kw1Var.p1.setTranslationY(M);
                kw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-bm.M(8.0f)) * floatValue3;
                kw1Var2.p1.setTranslationY(f2);
                kw1Var2.p1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                kw1Var.p1.getAvatarImageView().setScaleX(f3);
                kw1Var.p1.getAvatarImageView().setScaleY(f3);
                kw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                kw1Var2.p1.getAvatarImageView().setScaleX(f4);
                kw1Var2.p1.getAvatarImageView().setScaleY(f4);
                kw1Var2.p1.getAvatarImageView().setAlpha(f);
                g12 g12Var = kw1Var2.b1;
                if (g12Var != null) {
                    g12Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                f32 f32Var = (f32) this.b;
                t22 t22Var = (t22) this.c;
                if (f32Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    f32Var.f3.t = floatValue4;
                    t22Var.setTranslationY(-floatValue4);
                    o22 o22Var = f32Var.d;
                    if (o22Var != null) {
                        o22Var.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                c22 c22Var = (c22) this.b;
                ((jw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                f32 f32Var2 = c22Var.h0;
                f32Var2.l1();
                t22 t22Var2 = f32Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var2.p1;
                if (t22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    break;
                }
                break;
            case 9:
                eb2 eb2Var = (eb2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eb2Var.O.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                eb2Var.O.setTranslationY(((-r7.getHeight()) / 2.0f) * f5);
                eb2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-eb2Var.O.getHeight()) * f5);
                    i++;
                }
                break;
            case 10:
                om1 om1Var = (om1) this.b;
                pm1 pm1Var = (pm1) this.c;
                om1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm1Var.invalidate();
                break;
            case 11:
                n73 n73Var = (n73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    n73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                n73Var.m.l0.invalidate();
                break;
            case 12:
                ((je3) this.b).P((ig9) this.c);
                break;
            case 13:
                yi3 yi3Var = (yi3) this.b;
                qua quaVar = (qua) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                quaVar.setAlpha(f6);
                quaVar.setTranslationY((-bm.M(5.0f)) * floatValue7);
                yi3Var.E.setAlpha(floatValue7);
                yi3Var.E.setTranslationY(bm.M(5.0f) * f6);
                break;
            case 14:
                ((ck3) this.b).M.a5((am3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                hl4 hl4Var = (hl4) this.b;
                ((ml) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) hl4Var.c).size()) {
                    if (!eo5.b) {
                        ((View) ((ArrayList) hl4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 16:
                fd4 fd4Var = (fd4) this.b;
                HashSet hashSet = (HashSet) this.c;
                fd4Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = fd4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    ad4 ad4Var = (ad4) obj3;
                    if (!hashSet.contains(ad4Var.getTag())) {
                        ad4Var.setAlpha(Math.min(1.0f, fd4Var.I * 1.3f));
                    }
                }
                fd4Var.requestLayout();
                break;
            case 17:
                fd4 fd4Var2 = (fd4) this.b;
                i04 i04Var = (i04) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd4Var2.G = floatValue8;
                float B = lu2.B(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < fd4Var2.getChildCount()) {
                    fd4Var2.getChildAt(i).setAlpha(B);
                    i++;
                }
                fd4Var2.requestLayout();
                if (fd4Var2.G * fd4Var2.F < 1.0f) {
                    i04Var.run();
                    break;
                }
                break;
            case 18:
                yr4 yr4Var = (yr4) this.b;
                int[] iArr = (int[]) this.c;
                yr4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{vo2.f(floatValue9, iArr[0], yr4Var.h[0]), vo2.f(floatValue9, iArr[1], yr4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                yr4Var.b = linearGradient;
                linearGradient.setLocalMatrix(yr4Var.c);
                paint.setShader(yr4Var.b);
                yr4Var.a.r.put(0, paint);
                yr4Var.g.setColor(vo2.f(0.1f, vo2.f(floatValue9, iArr[1], yr4Var.h[1]), -1));
                yr4Var.f.setColor(vo2.f(0.1f, vo2.f(floatValue9, iArr[0], yr4Var.h[0]), -16777216));
                yr4Var.invalidateSelf();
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
                doc docVar = (doc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                docVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.Y != 1 ? 1.0f : 0.2f));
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
                yk8 yk8Var = photoViewer.F2;
                if (yk8Var != null) {
                    yk8Var.invalidateOutline();
                    break;
                }
                break;
            case 22:
                sl8 sl8Var = (sl8) this.b;
                ((tl8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sl8Var.invalidate();
                break;
            case 23:
                qj8 qj8Var = (qj8) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((lt8) qj8Var.c).r2;
                if (!(view2 instanceof vd2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((vd2) view2).q2();
                    break;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (bna.o() > 0) {
                        bm.Z3(profileStoriesView);
                        bm.g3(new o39(profileStoriesView, b), 180L);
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
                zb9 zb9Var = (zb9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        zb9Var.t0.b(zb9Var.A0, false);
                    }
                    float f7 = (floatValue11 - 0.5f) / 0.5f;
                    zb9Var.setRotationY((1.0f - f7) * (-90.0f));
                    zb9Var.B0 = (f7 * 0.3f) + 0.7f;
                    zb9Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue11 / 0.5f;
                    zb9Var.setRotationY(90.0f * f8);
                    zb9Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    zb9Var.invalidate();
                    break;
                }
            case 27:
                jq jqVar = (jq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - jqVar.b;
                ((hf9) jqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                jqVar.b = intValue2;
                break;
            case 28:
                df1 df1Var = (df1) this.b;
                qj9 qj9Var = (qj9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                df1Var.a = intValue3;
                qj9Var.b(intValue3);
                break;
            default:
                xs9 xs9Var = (xs9) this.b;
                View view3 = (View) this.c;
                xs9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
