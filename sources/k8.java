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
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public k8(mi4 mi4Var, View view) {
        this.a = (byte) 6;
        this.d = mi4Var;
        this.c = view;
        this.b = new zq3(this, (byte) 4);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 7:
                d24 d24Var = (d24) this.d;
                if (animator.equals(d24Var.Q0)) {
                    d24Var.Q0 = null;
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
                    p39 p39Var = ((c8) view).c;
                    if (p39Var.getAnimatedDrawable() != null) {
                        p39Var.getAnimatedDrawable().start();
                        break;
                    }
                }
                break;
            case 1:
                ws0 ws0Var = (ws0) obj3;
                a aVar = (a) ((sq) obj2).e;
                if (aVar != null) {
                    aVar.setAlpha(1.0f);
                }
                ws0Var.d.setLayerType(0, null);
                ws0Var.w = false;
                ws0Var.s = null;
                ws0Var.y = null;
                ws0Var.v0(1.0f);
                ((Runnable) obj).run();
                break;
            case 2:
                hz0 hz0Var = (hz0) obj3;
                ez0 ez0Var = (ez0) obj;
                xy0 xy0Var = (xy0) obj2;
                ViewGroup viewGroup = xy0Var.b;
                if (viewGroup == null) {
                    viewGroup = xy0Var.c;
                }
                if (viewGroup != null && xy0Var.m == null && (i = xy0Var.g) > 0 && (i2 = xy0Var.h) > 0) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        hz0.g(viewGroup, -xy0Var.i, new x0(xy0Var, ez0Var, (byte) 11));
                        hz0Var.b = null;
                        hz0Var.invalidate();
                        break;
                    } else {
                        xy0Var.m = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                        Canvas canvas = new Canvas(xy0Var.m);
                        canvas.translate(0.0f, -xy0Var.i);
                        viewGroup.draw(canvas);
                    }
                }
                ez0Var.d().setDrawingFromOverlay(false);
                ez0Var.release();
                hz0Var.b = null;
                hz0Var.invalidate();
                break;
            case 3:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    ((x76) obj).setText((String) obj3);
                    break;
                }
                break;
            case 4:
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
                chatActivityEnterView.F2();
                pq0 pq0Var = chatActivityEnterView.p0;
                if (pq0Var != null) {
                    pq0Var.setAlpha(0.0f);
                    chatActivityEnterView.p0.setScaleX(0.0f);
                    chatActivityEnterView.p0.setScaleY(0.0f);
                }
                if (chatActivityEnterView.G2 != null && chatActivityEnterView.T && !chatActivityEnterView.g3() && rd7.g1().getInt("voiceoncehint", 0) < 3) {
                    chatActivityEnterView.G2.k();
                    break;
                }
                break;
            case 5:
                ((ChatAttachAlertPhotoLayout) obj3).l0 = false;
                ((View) obj).setVisibility(4);
                ((ImageView) obj2).sendAccessibilityEvent(8);
                break;
            case 6:
                if (((mi4) obj3).b) {
                    ((View) obj).postDelayed((zq3) obj2, 300L);
                    break;
                }
                break;
            case 7:
                a89 a89Var = (a89) obj;
                z85 z85Var = (z85) obj2;
                d24 d24Var = (d24) obj3;
                if (animator.equals(d24Var.Q0)) {
                    int K0 = z85Var.K0();
                    a89Var.setTranslationY(0.0f);
                    if (a89Var == d24Var.H0) {
                        a89Var.setPadding(0, pm.M(36.0f), 0, pm.M(44.0f) + d24Var.s2);
                    } else if (a89Var == d24Var.l0) {
                        a89Var.setPadding(0, d24Var.f1, 0, pm.M(44.0f) + d24Var.s2);
                    } else if (a89Var == d24Var.T) {
                        a89Var.setPadding(pm.M(5.0f), pm.M(36.0f), pm.M(5.0f), pm.M(44.0f) + d24Var.s2);
                    }
                    if (K0 != -1) {
                        z85Var.g1(K0, 0);
                    }
                    d24Var.Q0 = null;
                    break;
                }
                break;
            case 8:
                nd5 nd5Var = (nd5) obj3;
                nd5Var.R0 = null;
                ((uc5) obj2).I = false;
                uc5 uc5Var = nd5Var.I;
                if (uc5Var != null) {
                    if (uc5Var.getParent() != null) {
                        nd5Var.removeView(nd5Var.I);
                        ((uc5) obj).e();
                    }
                    nd5Var.I = null;
                    break;
                }
                break;
            case 9:
                qv5 qv5Var = (qv5) obj2;
                qv5Var.setProgress(0.0f);
                qv5Var.invalidate();
                pm.F2(qv5Var);
                ViewTreeObserver viewTreeObserver = ((ViewGroup) obj).getViewTreeObserver();
                uv5 uv5Var = (uv5) obj3;
                View view2 = uv5Var.f;
                viewTreeObserver.removeOnPreDrawListener(uv5Var.F);
                if (uv5Var.g0 && !qv5Var.a) {
                    if (view2 instanceof tv5) {
                        ((tv5) view2).setScrimHidden(false);
                    } else {
                        view2.setVisibility(0);
                    }
                    if (view2 instanceof b05) {
                        b05 b05Var = (b05) view2;
                        FrameLayout frameLayout = b05Var.d;
                        frameLayout.invalidate();
                        frameLayout.invalidateDrawable(b05Var.e);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                launchActivity.I0 = null;
                launchActivity.B0.invalidate();
                launchActivity.q0.invalidate();
                launchActivity.q0.setImageDrawable(null);
                uxe uxeVar = launchActivity.q0;
                uxeVar.c = null;
                uxeVar.a.setShader(null);
                uxeVar.n = null;
                uxeVar.r = null;
                launchActivity.q0.setVisibility(8);
                launchActivity.r0.setVisibility(8);
                p39 p39Var2 = (p39) obj2;
                if (p39Var2 != null) {
                    p39Var2.setImageDrawable((n39) obj);
                }
                jq7.e().k(jq7.z4, new Object[0]);
                if (p39Var2 != null) {
                    p39Var2.setVisibility(0);
                }
                dk3.I4 = false;
                break;
            case 11:
                s3b s3bVar = (s3b) obj;
                f98 f98Var = ((h88) obj3).a;
                f98Var.Y2 = false;
                f98Var.Z2 = 1.0f;
                f98Var.invalidate();
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    f98Var.U2 = true;
                    try {
                        f98Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                s3bVar.setAllowDrawReaction(true);
                s3bVar.r = true;
                ImageReceiver imageReceiver = s3bVar.e;
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                en enVar = f98Var.S2;
                if (enVar != null) {
                    enVar.o(f98Var);
                    f98Var.S2 = null;
                    break;
                }
                break;
            default:
                d1a d1aVar = (d1a) obj3;
                d1aVar.w1 = null;
                d1aVar.invalidate();
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ((wf7) obj).run();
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
        this.a = (byte) 5;
        this.d = chatAttachAlertPhotoLayout;
        this.c = view;
        this.b = imageView;
    }

    public k8(AtomicBoolean atomicBoolean, x76 x76Var, String str) {
        this.a = (byte) 3;
        this.b = atomicBoolean;
        this.c = x76Var;
        this.d = str;
    }
}
