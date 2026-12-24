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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k24 implements hmd {
    public final /* synthetic */ n24 a;

    public k24(n24 n24Var) {
        this.a = n24Var;
    }

    @Override // hmd
    public final void a(boolean z, dmd dmdVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.r1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
            }
            n24 n24Var = this.a;
            if (z2) {
                n24Var.setOnShowListener(n24Var.K1);
                sn9 C0 = this.a.C0(false, f);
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
                n24Var.z0();
            }
            n24 n24Var2 = this.a;
            n24Var2.g0 = true;
            n24Var2.show();
            if (z2) {
                n24 n24Var3 = this.a;
                n24Var3.I1 = 4;
                n24Var3.b0.setAlpha(1);
                this.a.b.setTranslationY(cn.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        n24 n24Var4 = this.a;
        if (n24Var4.r1 != null) {
            try {
                n24Var4.b.setSystemUiVisibility(0);
                n24 n24Var5 = this.a;
                int i = n24Var5.E1;
                if (i != -2) {
                    n24Var5.r1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        if (this.a.n1.getVisibility() == 0) {
            this.a.b.setTranslationY(cn.M(10.0f) + r0.getMeasuredHeight());
            this.a.b0.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        n24 n24Var6 = this.a;
        if (!z2) {
            if (n24Var6.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            dmdVar.run();
            this.a.D();
            return;
        }
        TextureView textureView2 = n24Var6.l1.getTextureView();
        View controlsView = this.a.l1.getControlsView();
        ImageView textureImageView2 = this.a.l1.getTextureImageView();
        sn9 C02 = this.a.C0(true, f);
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
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, cn.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.b0, up.d, 0);
        FrameLayout frameLayout = this.a.n1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new v5(this, dmdVar, (byte) 21));
        animatorSet.start();
    }

    @Override // hmd
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        n24 n24Var = this.a;
        Activity activity = n24Var.r1;
        FrameLayout frameLayout = n24Var.n1;
        if (!z) {
            frameLayout.setVisibility(4);
            n24Var.F1 = false;
            if (activity == null) {
                return null;
            }
            try {
                n24Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(n24Var.E1);
                return null;
            } catch (Exception e) {
                tk4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(n24Var.l1.getAspectRatioView());
        n24Var.G1 = false;
        n24Var.F1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            n24Var.E1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            n24Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            tk4.g(e2, true);
            return null;
        }
    }

    @Override // hmd
    public final void c() {
        n24 n24Var = this.a;
        if (n24Var.l1.f()) {
            n24Var.D();
        }
    }

    @Override // hmd
    public final void e() {
        n24 n24Var = this.a;
        i24 i24Var = n24Var.k1;
        i24Var.setVisibility(0);
        n24Var.s1.setVisibility(0);
        n24Var.t1.setVisibility(4);
        i24Var.setKeepScreenOn(true);
        kmd kmdVar = n24Var.l1;
        kmdVar.setVisibility(4);
        kmdVar.getControlsView().setVisibility(4);
        kmdVar.getTextureView().setVisibility(4);
        if (kmdVar.getTextureImageView() != null) {
            kmdVar.getTextureImageView().setVisibility(4);
        }
        n24Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            i24Var.loadUrl(n24Var.D1, hashMap);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // hmd
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        n24 n24Var = this.a;
        kmd kmdVar = n24Var.l1;
        int[] iArr = n24Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(n24Var.r1);
            n24Var.F0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            n24Var.b.setTranslationY(0.0f);
            return null;
        }
        n24Var.H1 = true;
        kmdVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - n24Var.M();
        iArr[1] = (int) (iArr[1] - n24Var.b.getTranslationY());
        TextureView textureView2 = kmdVar.getTextureView();
        ImageView textureImageView = kmdVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(n24Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(n24Var.b0, up.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new zi2((Object) this, (byte) 20));
        animatorSet.start();
        return null;
    }

    @Override // hmd
    public final void g(kmd kmdVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // hmd
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // hmd
    public final boolean i() {
        return true;
    }

    @Override // hmd
    public final void d(float f) {
    }
}
