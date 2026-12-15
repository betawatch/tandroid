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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                mf0 mf0Var = (mf0) this.b;
                mf0 mf0Var2 = (mf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mf0Var.setScaleX(floatValue);
                mf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !mf0Var2.getImageReceiver().B()) {
                    mf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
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
                ((p62) this.b).accept(Float.valueOf(((i31) this.c).getTranslationY()));
                break;
            case 6:
                gw1 gw1Var = (gw1) this.b;
                gw1 gw1Var2 = (gw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var2.wa = floatValue3;
                gw1Var2.fragmentView.invalidate();
                gw1Var2.A0.invalidate();
                float f = 1.0f - floatValue3;
                float M = bm.M(8.0f) * f;
                gw1Var.p1.setTranslationY(M);
                gw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-bm.M(8.0f)) * floatValue3;
                gw1Var2.p1.setTranslationY(f2);
                gw1Var2.p1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                gw1Var.p1.getAvatarImageView().setScaleX(f3);
                gw1Var.p1.getAvatarImageView().setScaleY(f3);
                gw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                gw1Var2.p1.getAvatarImageView().setScaleX(f4);
                gw1Var2.p1.getAvatarImageView().setScaleY(f4);
                gw1Var2.p1.getAvatarImageView().setAlpha(f);
                d12 d12Var = gw1Var2.b1;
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
                ((vw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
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
                fb2 fb2Var = (fb2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fb2Var.O.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                fb2Var.O.setTranslationY(((-r7.getHeight()) / 2.0f) * f5);
                fb2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-fb2Var.O.getHeight()) * f5);
                    i++;
                }
                break;
            case 10:
                km1 km1Var = (km1) this.b;
                lm1 lm1Var = (lm1) this.c;
                km1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lm1Var.invalidate();
                break;
            case 11:
                z73 z73Var = (z73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    z73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                z73Var.m.l0.invalidate();
                break;
            case 12:
                ((ve3) this.b).P((bh9) this.c);
                break;
            case 13:
                jj3 jj3Var = (jj3) this.b;
                sva svaVar = (sva) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                svaVar.setAlpha(f6);
                svaVar.setTranslationY((-bm.M(5.0f)) * floatValue7);
                jj3Var.E.setAlpha(floatValue7);
                jj3Var.E.setTranslationY(bm.M(5.0f) * f6);
                break;
            case 14:
                ((ok3) this.b).M.b5((mm3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                tl4 tl4Var = (tl4) this.b;
                ((ml) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) tl4Var.c).size()) {
                    if (!yo5.b) {
                        ((View) ((ArrayList) tl4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 16:
                sd4 sd4Var = (sd4) this.b;
                HashSet hashSet = (HashSet) this.c;
                sd4Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = sd4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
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
                x24 x24Var = (x24) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd4Var2.G = floatValue8;
                float B = zu2.B(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < sd4Var2.getChildCount()) {
                    sd4Var2.getChildAt(i).setAlpha(B);
                    i++;
                }
                sd4Var2.requestLayout();
                if (sd4Var2.G * sd4Var2.F < 1.0f) {
                    x24Var.run();
                    break;
                }
                break;
            case 18:
                js4 js4Var = (js4) this.b;
                int[] iArr = (int[]) this.c;
                js4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{hp2.f(floatValue9, iArr[0], js4Var.h[0]), hp2.f(floatValue9, iArr[1], js4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                js4Var.b = linearGradient;
                linearGradient.setLocalMatrix(js4Var.c);
                paint.setShader(js4Var.b);
                js4Var.a.r.put(0, paint);
                js4Var.g.setColor(hp2.f(0.1f, hp2.f(floatValue9, iArr[1], js4Var.h[1]), -1));
                js4Var.f.setColor(hp2.f(0.1f, hp2.f(floatValue9, iArr[0], js4Var.h[0]), -16777216));
                js4Var.invalidateSelf();
                break;
            case 19:
                uh5 uh5Var = (uh5) this.b;
                tg5 tg5Var = (tg5) this.c;
                uh5Var.getClass();
                tg5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                uh5Var.invalidate();
                break;
            case 20:
                MediaController mediaController = (MediaController) this.b;
                mpc mpcVar = (mpc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                mpcVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * (mediaController.Y != 1 ? 1.0f : 0.2f));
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
                pl8 pl8Var = photoViewer.F2;
                if (pl8Var != null) {
                    pl8Var.invalidateOutline();
                    break;
                }
                break;
            case 22:
                jm8 jm8Var = (jm8) this.b;
                ((km8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jm8Var.invalidate();
                break;
            case 23:
                w88 w88Var = (w88) this.b;
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view2 = ((bu8) w88Var.c).r2;
                if (!(view2 instanceof yd2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((yd2) view2).r2();
                    break;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (doa.o() > 0) {
                        bm.Z3(profileStoriesView);
                        bm.g3(new f49(profileStoriesView, b), 180L);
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
                rc9 rc9Var = (rc9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 >= 0.5f) {
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        rc9Var.t0.b(rc9Var.A0, false);
                    }
                    float f7 = (floatValue11 - 0.5f) / 0.5f;
                    rc9Var.setRotationY((1.0f - f7) * (-90.0f));
                    rc9Var.B0 = (f7 * 0.3f) + 0.7f;
                    rc9Var.invalidate();
                    break;
                } else {
                    float f8 = floatValue11 / 0.5f;
                    rc9Var.setRotationY(90.0f * f8);
                    rc9Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    rc9Var.invalidate();
                    break;
                }
            case 27:
                kq kqVar = (kq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - kqVar.b;
                ((ag9) kqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                kqVar.b = intValue2;
                break;
            case 28:
                gf1 gf1Var = (gf1) this.b;
                qn9 qn9Var = (qn9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gf1Var.a = intValue3;
                qn9Var.b(intValue3);
                break;
            default:
                vt9 vt9Var = (vt9) this.b;
                View view3 = (View) this.c;
                vt9Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }
}
