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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bw3 implements f7g {
    public final /* synthetic */ ew3 a;

    public bw3(ew3 ew3Var) {
        this.a = ew3Var;
    }

    @Override // f7g
    public final void a(boolean z, b7g b7gVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.r1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
            ew3 ew3Var = this.a;
            if (z2) {
                ew3Var.setOnShowListener(ew3Var.K1);
                z69 C0 = this.a.C0(false, f);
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
                ew3Var.z0();
            }
            ew3 ew3Var2 = this.a;
            ew3Var2.g0 = true;
            ew3Var2.show();
            if (z2) {
                ew3 ew3Var3 = this.a;
                ew3Var3.I1 = 4;
                ew3Var3.b0.setAlpha(1);
                this.a.b.setTranslationY(pm.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        ew3 ew3Var4 = this.a;
        if (ew3Var4.r1 != null) {
            try {
                ew3Var4.b.setSystemUiVisibility(0);
                ew3 ew3Var5 = this.a;
                int i = ew3Var5.E1;
                if (i != -2) {
                    ew3Var5.r1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        if (this.a.n1.getVisibility() == 0) {
            this.a.b.setTranslationY(pm.M(10.0f) + r0.getMeasuredHeight());
            this.a.b0.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        ew3 ew3Var6 = this.a;
        if (!z2) {
            if (ew3Var6.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            b7gVar.run();
            this.a.C();
            return;
        }
        TextureView textureView2 = ew3Var6.l1.getTextureView();
        View controlsView = this.a.l1.getControlsView();
        ImageView textureImageView2 = this.a.l1.getTextureImageView();
        z69 C02 = this.a.C0(true, f);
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
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, pm.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.b0, hp.d, 0);
        FrameLayout frameLayout = this.a.n1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new w5(this, b7gVar, (byte) 21));
        animatorSet.start();
    }

    @Override // f7g
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        ew3 ew3Var = this.a;
        Activity activity = ew3Var.r1;
        FrameLayout frameLayout = ew3Var.n1;
        if (!z) {
            frameLayout.setVisibility(4);
            ew3Var.F1 = false;
            if (activity == null) {
                return null;
            }
            try {
                ew3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(ew3Var.E1);
                return null;
            } catch (Exception e) {
                xc4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(ew3Var.l1.getAspectRatioView());
        ew3Var.G1 = false;
        ew3Var.F1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            ew3Var.E1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            ew3Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            xc4.g(e2, true);
            return null;
        }
    }

    @Override // f7g
    public final void c() {
        ew3 ew3Var = this.a;
        if (ew3Var.l1.f()) {
            ew3Var.C();
        }
    }

    @Override // f7g
    public final void e() {
        ew3 ew3Var = this.a;
        aw3 aw3Var = ew3Var.k1;
        aw3Var.setVisibility(0);
        ew3Var.s1.setVisibility(0);
        ew3Var.t1.setVisibility(4);
        aw3Var.setKeepScreenOn(true);
        i7g i7gVar = ew3Var.l1;
        i7gVar.setVisibility(4);
        i7gVar.getControlsView().setVisibility(4);
        i7gVar.getTextureView().setVisibility(4);
        if (i7gVar.getTextureImageView() != null) {
            i7gVar.getTextureImageView().setVisibility(4);
        }
        ew3Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            aw3Var.loadUrl(ew3Var.D1, hashMap);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // f7g
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        ew3 ew3Var = this.a;
        i7g i7gVar = ew3Var.l1;
        int[] iArr = ew3Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(ew3Var.r1);
            ew3Var.F0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            ew3Var.b.setTranslationY(0.0f);
            return null;
        }
        ew3Var.H1 = true;
        i7gVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - ew3Var.M();
        iArr[1] = (int) (iArr[1] - ew3Var.b.getTranslationY());
        TextureView textureView2 = i7gVar.getTextureView();
        ImageView textureImageView = i7gVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(ew3Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(ew3Var.b0, hp.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new ve2((Object) this, (byte) 19));
        animatorSet.start();
        return null;
    }

    @Override // f7g
    public final void g(i7g i7gVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // f7g
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // f7g
    public final boolean i() {
        return true;
    }

    @Override // f7g
    public final void d(float f) {
    }
}
