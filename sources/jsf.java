// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.TextureView;
import android.view.WindowManager;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jsf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jsf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ksf ksfVar = (ksf) this.b;
                ksfVar.i = false;
                ksfVar.l.setAlpha(35);
                ksfVar.k.setAlpha(ws7.m1);
                ksfVar.j.setAlpha(35);
                ksfVar.c();
                break;
            case 1:
                wsf wsfVar = ((usf) this.b).c;
                wsfVar.S = false;
                wsfVar.requestLayout();
                break;
            case 2:
                hvf hvfVar = (hvf) this.b;
                hvfVar.R = 0.0f;
                hvfVar.S = 0.0f;
                gvf gvfVar = hvfVar.d;
                gvfVar.setScaleX(hvfVar.a0);
                gvfVar.setScaleY(hvfVar.a0);
                TextureView textureView = hvfVar.e;
                if (textureView != null) {
                    textureView.setScaleX(hvfVar.b0);
                    textureView.setScaleY(hvfVar.b0);
                }
                hvfVar.setTranslationY(0.0f);
                hvfVar.setTranslationX(0.0f);
                hvfVar.d0 = hvfVar.c0;
                hvfVar.f0 = null;
                break;
            case 3:
                kvf kvfVar = (kvf) this.b;
                kvfVar.U = kvfVar.T ? 1.0f : 0.0f;
                kvfVar.a(kvfVar.V, kvfVar.W);
                break;
            case 4:
                ((qvf) this.b).c.e();
                pm.P3(((qvf) this.b).a);
                if (((qvf) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((qvf) this.b).a.getSystemService("window");
                    ((qvf) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((qvf) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 5:
                wvf wvfVar = (wvf) this.b;
                AnimatorSet animatorSet = wvfVar.U;
                wvfVar.N = false;
                wvfVar.a0.e = false;
                if (wvfVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                wvfVar.c();
                break;
            case 6:
                ((ewf) this.b).e.setVisibility(8);
                break;
            case 7:
            default:
                super.onAnimationEnd(animator);
                break;
            case 8:
                ((dyf) this.b).o();
                break;
            case 9:
                wzf wzfVar = (wzf) this.b;
                if (wzfVar.V0 == animator) {
                    wzfVar.V0 = null;
                    break;
                }
                break;
            case 10:
                uzf uzfVar = (uzf) this.b;
                uzfVar.n = false;
                uzfVar.r = null;
                uzfVar.c.setLayerType(0, null);
                break;
            case 11:
                c0g c0gVar = (c0g) this.b;
                c0gVar.R = 0.0f;
                c0gVar.S = 0.0f;
                c0gVar.f0 = null;
                break;
            case 12:
                b1g b1gVar = (b1g) this.b;
                b1gVar.M = null;
                b1gVar.m0 = 1.0f;
                b1gVar.l0 = 0.0f;
                b1gVar.k0 = 0.0f;
                b1gVar.b();
                break;
            case 13:
                o2g o2gVar = (o2g) this.b;
                EditTextBoldCursor editTextBoldCursor = o2gVar.b;
                if (o2gVar.s == animator) {
                    o2gVar.s = null;
                    o2gVar.a.setVisibility(o2gVar.H ? 4 : 0);
                    editTextBoldCursor.setVisibility(o2gVar.H ? 0 : 4);
                    if (o2gVar.H && !o2gVar.I) {
                        editTextBoldCursor.requestFocus();
                        pm.J3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 14:
                d3g d3gVar = (d3g) this.b;
                d3gVar.n = null;
                d3gVar.d.setVisibility(d3gVar.x ? 4 : 0);
                d3gVar.f.setVisibility(d3gVar.y ? 0 : 4);
                break;
            case 15:
                ((n7g) this.b).i0 = null;
                break;
            case 16:
                ((o8g) ((aw) this.b).b).c.setVisibility(4);
                break;
            case 17:
                ((ucg) this.b).O = null;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        switch (this.a) {
            case 7:
                hxf hxfVar = (hxf) this.b;
                hxfVar.e = hxfVar.c;
                hxfVar.f = hxfVar.d;
                SecureRandom secureRandom = Utilities.b;
                hxfVar.c = pm.M(12.0f) + secureRandom.nextInt(pm.M(16.0f));
                hxfVar.d = pm.M(12.0f) + secureRandom.nextInt(pm.M(16.0f));
                ValueAnimator valueAnimator = hxfVar.b;
                if (valueAnimator != null) {
                    valueAnimator.start();
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator, z);
                break;
        }
    }
}
