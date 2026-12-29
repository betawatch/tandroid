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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ez3 implements szf {
    public final /* synthetic */ hz3 a;

    public ez3(hz3 hz3Var) {
        this.a = hz3Var;
    }

    @Override // szf
    public final void a(boolean z, ozf ozfVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.r1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
            hz3 hz3Var = this.a;
            if (z2) {
                hz3Var.setOnShowListener(hz3Var.K1);
                ag9 C0 = this.a.C0(false, f);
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
                hz3Var.z0();
            }
            hz3 hz3Var2 = this.a;
            hz3Var2.g0 = true;
            hz3Var2.show();
            if (z2) {
                hz3 hz3Var3 = this.a;
                hz3Var3.I1 = 4;
                hz3Var3.b0.setAlpha(1);
                this.a.b.setTranslationY(nm.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        hz3 hz3Var4 = this.a;
        if (hz3Var4.r1 != null) {
            try {
                hz3Var4.b.setSystemUiVisibility(0);
                hz3 hz3Var5 = this.a;
                int i = hz3Var5.E1;
                if (i != -2) {
                    hz3Var5.r1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        if (this.a.n1.getVisibility() == 0) {
            this.a.b.setTranslationY(nm.M(10.0f) + r0.getMeasuredHeight());
            this.a.b0.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        hz3 hz3Var6 = this.a;
        if (!z2) {
            if (hz3Var6.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            ozfVar.run();
            this.a.C();
            return;
        }
        TextureView textureView2 = hz3Var6.l1.getTextureView();
        View controlsView = this.a.l1.getControlsView();
        ImageView textureImageView2 = this.a.l1.getTextureImageView();
        ag9 C02 = this.a.C0(true, f);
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
        animatorSet.addListener(new u5(this, ozfVar, (byte) 21));
        animatorSet.start();
    }

    @Override // szf
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        hz3 hz3Var = this.a;
        Activity activity = hz3Var.r1;
        FrameLayout frameLayout = hz3Var.n1;
        if (!z) {
            frameLayout.setVisibility(4);
            hz3Var.F1 = false;
            if (activity == null) {
                return null;
            }
            try {
                hz3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(hz3Var.E1);
                return null;
            } catch (Exception e) {
                ug4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(hz3Var.l1.getAspectRatioView());
        hz3Var.G1 = false;
        hz3Var.F1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            hz3Var.E1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            hz3Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            ug4.g(e2, true);
            return null;
        }
    }

    @Override // szf
    public final void c() {
        hz3 hz3Var = this.a;
        if (hz3Var.l1.f()) {
            hz3Var.C();
        }
    }

    @Override // szf
    public final void e() {
        hz3 hz3Var = this.a;
        dz3 dz3Var = hz3Var.k1;
        dz3Var.setVisibility(0);
        hz3Var.s1.setVisibility(0);
        hz3Var.t1.setVisibility(4);
        dz3Var.setKeepScreenOn(true);
        vzf vzfVar = hz3Var.l1;
        vzfVar.setVisibility(4);
        vzfVar.getControlsView().setVisibility(4);
        vzfVar.getTextureView().setVisibility(4);
        if (vzfVar.getTextureImageView() != null) {
            vzfVar.getTextureImageView().setVisibility(4);
        }
        hz3Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            dz3Var.loadUrl(hz3Var.D1, hashMap);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // szf
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        hz3 hz3Var = this.a;
        vzf vzfVar = hz3Var.l1;
        int[] iArr = hz3Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(hz3Var.r1);
            hz3Var.F0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            hz3Var.b.setTranslationY(0.0f);
            return null;
        }
        hz3Var.H1 = true;
        vzfVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - hz3Var.M();
        iArr[1] = (int) (iArr[1] - hz3Var.b.getTranslationY());
        TextureView textureView2 = vzfVar.getTextureView();
        ImageView textureImageView = vzfVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(hz3Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(hz3Var.b0, fp.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new dh2((Object) this, (byte) 19));
        animatorSet.start();
        return null;
    }

    @Override // szf
    public final void g(vzf vzfVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // szf
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // szf
    public final boolean i() {
        return true;
    }

    @Override // szf
    public final void d(float f) {
    }
}
