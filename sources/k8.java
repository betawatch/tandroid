// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public k8(lq4 lq4Var, View view) {
        this.a = (byte) 5;
        this.d = lq4Var;
        this.c = view;
        this.b = new t04(this, (byte) 1);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 6:
                i94 i94Var = (i94) this.d;
                if (animator.equals(i94Var.Q0)) {
                    i94Var.Q0 = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj3).y.remove((AnimatorSet) obj2);
                View view = (View) obj;
                if (view instanceof c8) {
                    ti9 ti9Var = ((c8) view).c;
                    if (ti9Var.getAnimatedDrawable() != null) {
                        ti9Var.getAnimatedDrawable().start();
                        break;
                    }
                }
                break;
            case 1:
                iu0 iu0Var = (iu0) obj3;
                a aVar = (a) ((dr) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                iu0Var.d.setLayerType(0, null);
                iu0Var.w = false;
                iu0Var.s = null;
                iu0Var.y = null;
                iu0Var.v0(1.0f);
                ((Runnable) obj).run();
                break;
            case 2:
                x01 x01Var = (x01) obj3;
                u01 u01Var = (u01) obj;
                o01 o01Var = (o01) obj2;
                ViewGroup viewGroup = o01Var.b;
                if (viewGroup == null) {
                    viewGroup = o01Var.c;
                }
                if (viewGroup != null && o01Var.m == null && (i = o01Var.g) > 0 && (i2 = o01Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        x01.g(viewGroup, -o01Var.i, new x0(o01Var, u01Var, (byte) 11));
                        x01Var.b = null;
                        x01Var.invalidate();
                        break;
                    } else {
                        o01Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                        Canvas canvas = new Canvas(o01Var.m);
                        canvas.translate(0.0f, -o01Var.i);
                        viewGroup.draw(canvas);
                    }
                }
                u01Var.d().setDrawingFromOverlay(false);
                u01Var.release();
                x01Var.b = null;
                x01Var.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null) {
                    chatActivityEnterView.e2.removeView(chatActivityEnterView.i1);
                    viewGroup2.addView(chatActivityEnterView.i1, (ViewGroup.LayoutParams) obj);
                }
                chatActivityEnterView.i1.setAlpha(1.0f);
                chatActivityEnterView.l1.setAlpha(1.0f);
                chatActivityEnterView.h = 0.0f;
                chatActivityEnterView.n = 0.0f;
                chatActivityEnterView.E2();
                yr0 yr0Var = chatActivityEnterView.p0;
                if (yr0Var != null) {
                    yr0Var.setAlpha(0.0f);
                    chatActivityEnterView.p0.setScaleX(0.0f);
                    chatActivityEnterView.p0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.G2 != null && chatActivityEnterView.T && !chatActivityEnterView.e3() && wp7.g1().getInt("voiceoncehint", 0) < 3) {
                    chatActivityEnterView.G2.k();
                    break;
                }
                break;
            case 4:
                ((ChatAttachAlertPhotoLayout) obj3).l0 = false;
                ((View) obj).setVisibility(4);
                ((ImageView) obj2).sendAccessibilityEvent(8);
                break;
            case 5:
                if (((lq4) obj3).a) {
                    ((View) obj).postDelayed((t04) obj2, 300L);
                    break;
                }
                break;
            case 6:
                pn9 pn9Var = (pn9) obj;
                ph5 ph5Var = (ph5) obj2;
                i94 i94Var = (i94) obj3;
                if (animator.equals(i94Var.Q0)) {
                    int K0 = ph5Var.K0();
                    pn9Var.setTranslationY(0.0f);
                    if (pn9Var == i94Var.H0) {
                        pn9Var.setPadding(0, an.M(36.0f), 0, an.M(44.0f) + i94Var.s2);
                    } else if (pn9Var == i94Var.l0) {
                        pn9Var.setPadding(0, i94Var.f1, 0, an.M(44.0f) + i94Var.s2);
                    } else if (pn9Var == i94Var.T) {
                        pn9Var.setPadding(an.M(5.0f), an.M(36.0f), an.M(5.0f), an.M(44.0f) + i94Var.s2);
                    }
                    if (K0 != -1) {
                        ph5Var.g1(K0, 0);
                    }
                    i94Var.Q0 = null;
                    break;
                }
                break;
            case 7:
                on5 on5Var = (on5) obj3;
                on5Var.R0 = null;
                ((nm5) obj2).I = false;
                nm5 nm5Var = on5Var.I;
                if (nm5Var != null) {
                    if (nm5Var.getParent() != null) {
                        on5Var.removeView(on5Var.I);
                        ((nm5) obj).e();
                    }
                    on5Var.I = null;
                    break;
                }
                break;
            case 8:
                s66 s66Var = (s66) obj2;
                s66Var.setProgress(0.0f);
                s66Var.invalidate();
                an.F2(s66Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                w66 w66Var = (w66) obj3;
                View view2 = w66Var.f;
                viewTreeObserver.removeOnPreDrawListener(w66Var.F);
                if (w66Var.g0 && !s66Var.a) {
                    if (view2 instanceof v66) {
                        ((v66) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof q85) {
                        q85 q85Var = (q85) view2;
                        FrameLayout frameLayout = q85Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(q85Var.e);
                        break;
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                launchActivity.I0 = null;
                launchActivity.B0.invalidate();
                launchActivity.q0.invalidate();
                launchActivity.q0.setImageDrawable(null);
                gtd gtdVar = launchActivity.q0;
                gtdVar.c = null;
                gtdVar.a.setShader(null);
                gtdVar.n = null;
                gtdVar.r = null;
                launchActivity.q0.setVisibility(8);
                launchActivity.r0.setVisibility(8);
                ti9 ti9Var2 = (ti9) obj2;
                if (ti9Var2 != null) {
                    ti9Var2.setImageDrawable((qi9) obj);
                }
                q28.e().k(q28.z4, new Object[0]);
                if (ti9Var2 != null) {
                    ti9Var2.setVisibility(0);
                }
                yp3.I4 = false;
                break;
            case 10:
                rob robVar = (rob) obj;
                fm8 fm8Var = ((ll8) obj3).a;
                fm8Var.Y2 = false;
                fm8Var.Z2 = 1.0f;
                fm8Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    fm8Var.U2 = true;
                    try {
                        fm8Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                robVar.setAllowDrawReaction(true);
                robVar.r = true;
                ImageReceiver imageReceiver = robVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                pn pnVar = fm8Var.S2;
                if (pnVar != null) {
                    pnVar.o(fm8Var);
                    fm8Var.S2 = null;
                    break;
                }
                break;
            default:
                pia piaVar = (pia) obj3;
                piaVar.w1 = null;
                piaVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((cs7) obj).run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public k8(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, View view, ImageView imageView) {
        this.a = (byte) 4;
        this.d = chatAttachAlertPhotoLayout;
        this.c = view;
        this.b = imageView;
    }
}
