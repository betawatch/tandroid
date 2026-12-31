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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mx3 implements k7g {
    public final /* synthetic */ px3 a;

    public mx3(px3 px3Var) {
        this.a = px3Var;
    }

    @Override // k7g
    public final void a(boolean z, g7g g7gVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.r1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            px3 px3Var = this.a;
            if (z2) {
                px3Var.setOnShowListener(px3Var.K1);
                pa9 B0 = this.a.B0(false, f);
                TextureView textureView = this.a.l1.getTextureView();
                ImageView textureImageView = this.a.l1.getTextureImageView();
                float f2 = B0.c / textureView.getLayoutParams().width;
                textureImageView.setScaleX(f2);
                textureImageView.setScaleY(f2);
                textureImageView.setTranslationX(B0.a);
                textureImageView.setTranslationY(B0.b);
                textureView.setScaleX(f2);
                textureView.setScaleY(f2);
                textureView.setTranslationX(B0.a);
                textureView.setTranslationY(B0.b);
            } else {
                px3Var.y0();
            }
            px3 px3Var2 = this.a;
            px3Var2.g0 = true;
            px3Var2.show();
            if (z2) {
                px3 px3Var3 = this.a;
                px3Var3.I1 = 4;
                px3Var3.b0.setAlpha(1);
                this.a.b.setTranslationY(pm.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        px3 px3Var4 = this.a;
        if (px3Var4.r1 != null) {
            try {
                px3Var4.b.setSystemUiVisibility(0);
                px3 px3Var5 = this.a;
                int i = px3Var5.E1;
                if (i != -2) {
                    px3Var5.r1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        if (this.a.n1.getVisibility() == 0) {
            this.a.b.setTranslationY(pm.M(10.0f) + r0.getMeasuredHeight());
            this.a.b0.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        px3 px3Var6 = this.a;
        if (!z2) {
            if (px3Var6.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            g7gVar.run();
            this.a.C();
            return;
        }
        TextureView textureView2 = px3Var6.l1.getTextureView();
        View controlsView = this.a.l1.getControlsView();
        ImageView textureImageView2 = this.a.l1.getTextureImageView();
        pa9 B02 = this.a.B0(true, f);
        float width = B02.c / textureView2.getWidth();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property, width);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property2, width);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property3, B02.a);
        Property property4 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property4, B02.b);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, width);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, width);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, B02.a);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, B02.b);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, pm.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.b0, hp.d, 0);
        FrameLayout frameLayout = this.a.n1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new w5(this, g7gVar, (byte) 21));
        animatorSet.start();
    }

    @Override // k7g
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        px3 px3Var = this.a;
        Activity activity = px3Var.r1;
        FrameLayout frameLayout = px3Var.n1;
        if (!z) {
            frameLayout.setVisibility(4);
            px3Var.F1 = false;
            if (activity == null) {
                return null;
            }
            try {
                px3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(px3Var.E1);
                return null;
            } catch (Exception e) {
                qe4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(px3Var.l1.getAspectRatioView());
        px3Var.G1 = false;
        px3Var.F1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            px3Var.E1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            px3Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            qe4.g(e2, true);
            return null;
        }
    }

    @Override // k7g
    public final void c() {
        px3 px3Var = this.a;
        if (px3Var.l1.f()) {
            px3Var.C();
        }
    }

    @Override // k7g
    public final void e() {
        px3 px3Var = this.a;
        lx3 lx3Var = px3Var.k1;
        lx3Var.setVisibility(0);
        px3Var.s1.setVisibility(0);
        px3Var.t1.setVisibility(4);
        lx3Var.setKeepScreenOn(true);
        n7g n7gVar = px3Var.l1;
        n7gVar.setVisibility(4);
        n7gVar.getControlsView().setVisibility(4);
        n7gVar.getTextureView().setVisibility(4);
        if (n7gVar.getTextureImageView() != null) {
            n7gVar.getTextureImageView().setVisibility(4);
        }
        px3Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            lx3Var.loadUrl(px3Var.D1, hashMap);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // k7g
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        px3 px3Var = this.a;
        n7g n7gVar = px3Var.l1;
        int[] iArr = px3Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(px3Var.r1);
            px3Var.E0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            px3Var.b.setTranslationY(0.0f);
            return null;
        }
        px3Var.H1 = true;
        n7gVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - px3Var.L();
        iArr[1] = (int) (iArr[1] - px3Var.b.getTranslationY());
        TextureView textureView2 = n7gVar.getTextureView();
        ImageView textureImageView = n7gVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(px3Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(px3Var.b0, hp.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new qf2((Object) this, (byte) 19));
        animatorSet.start();
        return null;
    }

    @Override // k7g
    public final void g(n7g n7gVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // k7g
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // k7g
    public final boolean i() {
        return true;
    }

    @Override // k7g
    public final void d(float f) {
    }
}
