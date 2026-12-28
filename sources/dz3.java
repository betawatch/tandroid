// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashMap;
import org.telegram.messenger.BringAppForegroundService;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dz3 implements xvf {
    public final /* synthetic */ gz3 a;

    public dz3(gz3 gz3Var) {
        this.a = gz3Var;
    }

    @Override // xvf
    public final void a(boolean z, svf svfVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.r1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
            gz3 gz3Var = this.a;
            if (z2) {
                gz3Var.setOnShowListener(gz3Var.K1);
                ie9 C0 = this.a.C0(false, f);
                TextureView textureView = this.a.l1.getTextureView();
                ImageView textureImageView = this.a.l1.getTextureImageView();
                float f2 = C0.c / textureView.getLayoutParams().width;
                textureImageView.setScaleX(f2);
                textureImageView.setScaleY(f2);
                textureImageView.setTranslationX(C0.a);
                textureImageView.setTranslationY(C0.b);
                textureView.setScaleX(f2);
                textureView.setScaleY(f2);
                textureView.setTranslationX(C0.a);
                textureView.setTranslationY(C0.b);
            } else {
                gz3Var.z0();
            }
            gz3 gz3Var2 = this.a;
            gz3Var2.g0 = true;
            gz3Var2.show();
            if (z2) {
                gz3 gz3Var3 = this.a;
                gz3Var3.I1 = 4;
                gz3Var3.b0.setAlpha(1);
                this.a.b.setTranslationY(nm.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        gz3 gz3Var4 = this.a;
        if (gz3Var4.r1 != null) {
            try {
                gz3Var4.b.setSystemUiVisibility(0);
                gz3 gz3Var5 = this.a;
                int i = gz3Var5.E1;
                if (i != -2) {
                    gz3Var5.r1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        if (this.a.n1.getVisibility() == 0) {
            this.a.b.setTranslationY(nm.M(10.0f) + r0.getMeasuredHeight());
            this.a.b0.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        gz3 gz3Var6 = this.a;
        if (!z2) {
            if (gz3Var6.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            svfVar.run();
            this.a.C();
            return;
        }
        TextureView textureView2 = gz3Var6.l1.getTextureView();
        View controlsView = this.a.l1.getControlsView();
        ImageView textureImageView2 = this.a.l1.getTextureImageView();
        ie9 C02 = this.a.C0(true, f);
        float width = C02.c / textureView2.getWidth();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property, width);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property2, width);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property3, C02.a);
        Property property4 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property4, C02.b);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, width);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, width);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, C02.a);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, C02.b);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, nm.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.b0, fp.d, 0);
        FrameLayout frameLayout = this.a.n1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new u5(this, svfVar, (byte) 21));
        animatorSet.start();
    }

    @Override // xvf
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        gz3 gz3Var = this.a;
        Activity activity = gz3Var.r1;
        FrameLayout frameLayout = gz3Var.n1;
        if (!z) {
            frameLayout.setVisibility(4);
            gz3Var.F1 = false;
            if (activity == null) {
                return null;
            }
            try {
                gz3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(gz3Var.E1);
                return null;
            } catch (Exception e) {
                tg4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(gz3Var.l1.getAspectRatioView());
        gz3Var.G1 = false;
        gz3Var.F1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            gz3Var.E1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            gz3Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            tg4.g(e2, true);
            return null;
        }
    }

    @Override // xvf
    public final void c() {
        gz3 gz3Var = this.a;
        if (gz3Var.l1.f()) {
            gz3Var.C();
        }
    }

    @Override // xvf
    public final void e() {
        gz3 gz3Var = this.a;
        cz3 cz3Var = gz3Var.k1;
        cz3Var.setVisibility(0);
        gz3Var.s1.setVisibility(0);
        gz3Var.t1.setVisibility(4);
        cz3Var.setKeepScreenOn(true);
        awf awfVar = gz3Var.l1;
        awfVar.setVisibility(4);
        awfVar.getControlsView().setVisibility(4);
        awfVar.getTextureView().setVisibility(4);
        if (awfVar.getTextureImageView() != null) {
            awfVar.getTextureImageView().setVisibility(4);
        }
        gz3Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            cz3Var.loadUrl(gz3Var.D1, hashMap);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // xvf
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        gz3 gz3Var = this.a;
        awf awfVar = gz3Var.l1;
        int[] iArr = gz3Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(gz3Var.r1);
            gz3Var.F0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            gz3Var.b.setTranslationY(0.0f);
            return null;
        }
        gz3Var.H1 = true;
        awfVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - gz3Var.M();
        iArr[1] = (int) (iArr[1] - gz3Var.b.getTranslationY());
        TextureView textureView2 = awfVar.getTextureView();
        ImageView textureImageView = awfVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(gz3Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(gz3Var.b0, fp.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new ch2((Object) this, (byte) 19));
        animatorSet.start();
        return null;
    }

    @Override // xvf
    public final void g(awf awfVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override // xvf
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // xvf
    public final boolean i() {
        return true;
    }

    @Override // xvf
    public final void d(float f) {
    }
}
