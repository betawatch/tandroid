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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = 0;
        switch (this.a) {
            case 0:
                y02 y02Var = (y02) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (y02Var != null) {
                    y02Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                af0 af0Var = (af0) this.b;
                af0 af0Var2 = (af0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                af0Var.setScaleX(floatValue);
                af0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !af0Var2.getImageReceiver().B()) {
                    af0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    break;
                }
                break;
            case 2:
                mg0 mg0Var = (mg0) this.b;
                sl1 sl1Var = (sl1) this.c;
                sl1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = mg0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    sl1 sl1Var2 = (sl1) obj;
                    if (sl1Var2 != sl1Var) {
                        sl1Var2.f = (int) ((sl1Var2.g / 255.0f) * (255 - sl1Var.f));
                    }
                }
                mg0Var.invalidate();
                break;
            case 3:
                mg0 mg0Var2 = (mg0) this.b;
                nl1 nl1Var = (nl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = mg0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    nl1 nl1Var2 = (nl1) obj2;
                    if (nl1Var2 == nl1Var) {
                        nl1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        nl1Var2.d = (int) ((1.0f - floatValue2) * nl1Var2.e);
                    }
                }
                mg0Var2.invalidate();
                break;
            case 4:
                ((sw) this.b).accept(Float.valueOf(((x21) this.c).getTranslationY()));
                break;
            case 5:
                ((j62) this.b).accept(Float.valueOf(((x21) this.c).getTranslationY()));
                break;
            case 6:
                bw1 bw1Var = (bw1) this.b;
                bw1 bw1Var2 = (bw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var2.ta = floatValue3;
                bw1Var2.fragmentView.invalidate();
                bw1Var2.A0.invalidate();
                float f = 1.0f - floatValue3;
                float M = ol.M(8.0f) * f;
                bw1Var.p1.setTranslationY(M);
                bw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f2 = (-ol.M(8.0f)) * floatValue3;
                bw1Var2.p1.setTranslationY(f2);
                bw1Var2.p1.getAvatarImageView().setTranslationY(-f2);
                float f3 = (floatValue3 * 0.2f) + 0.8f;
                bw1Var.p1.getAvatarImageView().setScaleX(f3);
                bw1Var.p1.getAvatarImageView().setScaleY(f3);
                bw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f4 = (0.2f * f) + 0.8f;
                bw1Var2.p1.getAvatarImageView().setScaleX(f4);
                bw1Var2.p1.getAvatarImageView().setScaleY(f4);
                bw1Var2.p1.getAvatarImageView().setAlpha(f);
                x02 x02Var = bw1Var2.b1;
                if (x02Var != null) {
                    x02Var.setAlpha(f);
                    break;
                }
                break;
            case 7:
                w22 w22Var = (w22) this.b;
                k22 k22Var = (k22) this.c;
                if (w22Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    w22Var.f3.t = floatValue4;
                    k22Var.setTranslationY(-floatValue4);
                    f22 f22Var = w22Var.d;
                    if (f22Var != null) {
                        f22Var.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                t12 t12Var = (t12) this.b;
                ((zv3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                w22 w22Var2 = t12Var.h0;
                w22Var2.l1();
                k22 k22Var2 = w22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var2.p1;
                if (k22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.t();
                    break;
                }
                break;
            case 9:
                ua2 ua2Var = (ua2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ua2Var.O.setAlpha(floatValue5);
                float f5 = 1.0f - floatValue5;
                ua2Var.O.setTranslationY(((-r5.getHeight()) / 2.0f) * f5);
                ua2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-ua2Var.O.getHeight()) * f5);
                    i++;
                }
                break;
            case 10:
                dm1 dm1Var = (dm1) this.b;
                em1 em1Var = (em1) this.c;
                dm1Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                em1Var.invalidate();
                break;
            case 11:
                d73 d73Var = (d73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    d73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                d73Var.m.l0.invalidate();
                break;
            case 12:
                ((yd3) this.b).P((pd9) this.c);
                break;
            case 13:
                mi3 mi3Var = (mi3) this.b;
                ura uraVar = (ura) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f6 = 1.0f - floatValue7;
                uraVar.setAlpha(f6);
                uraVar.setTranslationY((-ol.M(5.0f)) * floatValue7);
                mi3Var.E.setAlpha(floatValue7);
                mi3Var.E.setTranslationY(ol.M(5.0f) * f6);
                break;
            case 14:
                ((sj3) this.b).M.a5((ql3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 15:
                qk4 qk4Var = (qk4) this.b;
                ((zk) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) qk4Var.c).size()) {
                    if (!mm5.b) {
                        ((View) ((ArrayList) qk4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                break;
            case 16:
                hr4 hr4Var = (hr4) this.b;
                int[] iArr = (int[]) this.c;
                hr4Var.getClass();
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{lo2.f(floatValue8, iArr[0], hr4Var.h[0]), lo2.f(floatValue8, iArr[1], hr4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                hr4Var.b = linearGradient;
                linearGradient.setLocalMatrix(hr4Var.c);
                paint.setShader(hr4Var.b);
                hr4Var.a.r.put(0, paint);
                hr4Var.g.setColor(lo2.f(0.1f, lo2.f(floatValue8, iArr[1], hr4Var.h[1]), -1));
                hr4Var.f.setColor(lo2.f(0.1f, lo2.f(floatValue8, iArr[0], hr4Var.h[0]), -16777216));
                hr4Var.invalidateSelf();
                break;
            case 17:
                hf5 hf5Var = (hf5) this.b;
                fe5 fe5Var = (fe5) this.c;
                hf5Var.getClass();
                fe5Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hf5Var.invalidate();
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
                if (!(view2 instanceof ld2)) {
                    view2.invalidate();
                    break;
                } else {
                    ((ld2) view2).r2();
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
                        ol.X3(profileStoriesView);
                        ol.e3(new rj8(profileStoriesView, (byte) 21), 180L);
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
                wp wpVar = (wp) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - wpVar.b;
                ((mc9) wpVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                wpVar.b = intValue2;
                break;
            case 26:
                se1 se1Var = (se1) this.b;
                jk9 jk9Var = (jk9) this.c;
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                se1Var.a = intValue3;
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
                c75[] c75VarArr = (c75[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < c75VarArr.length) {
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
