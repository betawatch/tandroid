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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rv3 implements t2d {
    public final /* synthetic */ uv3 a;

    public rv3(uv3 uv3Var) {
        this.a = uv3Var;
    }

    @Override // t2d
    public final void a(boolean z, p2d p2dVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.s1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    ed4.g(th, true);
                }
            }
            uv3 uv3Var = this.a;
            if (z2) {
                uv3Var.setOnShowListener(uv3Var.L1);
                o99 H0 = this.a.H0(false, f);
                TextureView textureView = this.a.m1.getTextureView();
                ImageView textureImageView = this.a.m1.getTextureImageView();
                float f2 = H0.c / textureView.getLayoutParams().width;
                textureImageView.setScaleX(f2);
                textureImageView.setScaleY(f2);
                textureImageView.setTranslationX(H0.a);
                textureImageView.setTranslationY(H0.b);
                textureView.setScaleX(f2);
                textureView.setScaleY(f2);
                textureView.setTranslationX(H0.a);
                textureView.setTranslationY(H0.b);
            } else {
                uv3Var.E0();
            }
            uv3 uv3Var2 = this.a;
            uv3Var2.f0 = true;
            uv3Var2.show();
            if (z2) {
                uv3 uv3Var3 = this.a;
                uv3Var3.J1 = 4;
                uv3Var3.Z.setAlpha(1);
                this.a.b.setTranslationY(hl.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        uv3 uv3Var4 = this.a;
        if (uv3Var4.s1 != null) {
            try {
                uv3Var4.b.setSystemUiVisibility(0);
                uv3 uv3Var5 = this.a;
                int i = uv3Var5.F1;
                if (i != -2) {
                    uv3Var5.s1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        if (this.a.o1.getVisibility() == 0) {
            this.a.b.setTranslationY(hl.M(10.0f) + r0.getMeasuredHeight());
            this.a.Z.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        uv3 uv3Var6 = this.a;
        if (!z2) {
            if (uv3Var6.o1.getVisibility() == 0) {
                this.a.o1.setAlpha(1.0f);
                this.a.o1.setVisibility(4);
            }
            p2dVar.run();
            this.a.H();
            return;
        }
        TextureView textureView2 = uv3Var6.m1.getTextureView();
        View controlsView = this.a.m1.getControlsView();
        ImageView textureImageView2 = this.a.m1.getTextureImageView();
        o99 H02 = this.a.H0(true, f);
        float width = H02.c / textureView2.getWidth();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property, width);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property2, width);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property3, H02.a);
        Property property4 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textureImageView2, (Property<ImageView, Float>) property4, H02.b);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, width);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, width);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, H02.a);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, H02.b);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, hl.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.Z, sn.d, 0);
        FrameLayout frameLayout = this.a.o1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new v5(this, p2dVar, (byte) 19));
        animatorSet.start();
    }

    @Override // t2d
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        uv3 uv3Var = this.a;
        Activity activity = uv3Var.s1;
        FrameLayout frameLayout = uv3Var.o1;
        if (!z) {
            frameLayout.setVisibility(4);
            uv3Var.G1 = false;
            if (activity == null) {
                return null;
            }
            try {
                uv3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(uv3Var.F1);
                return null;
            } catch (Exception e) {
                ed4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(uv3Var.m1.getAspectRatioView());
        uv3Var.H1 = false;
        uv3Var.G1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            uv3Var.F1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            uv3Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            ed4.g(e2, true);
            return null;
        }
    }

    @Override // t2d
    public final void c() {
        uv3 uv3Var = this.a;
        if (uv3Var.m1.f()) {
            uv3Var.H();
        }
    }

    @Override // t2d
    public final void e() {
        uv3 uv3Var = this.a;
        qv3 qv3Var = uv3Var.l1;
        qv3Var.setVisibility(0);
        uv3Var.t1.setVisibility(0);
        uv3Var.u1.setVisibility(4);
        qv3Var.setKeepScreenOn(true);
        w2d w2dVar = uv3Var.m1;
        w2dVar.setVisibility(4);
        w2dVar.getControlsView().setVisibility(4);
        w2dVar.getTextureView().setVisibility(4);
        if (w2dVar.getTextureImageView() != null) {
            w2dVar.getTextureImageView().setVisibility(4);
        }
        uv3Var.m1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            qv3Var.loadUrl(uv3Var.E1, hashMap);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // t2d
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        uv3 uv3Var = this.a;
        w2d w2dVar = uv3Var.m1;
        int[] iArr = uv3Var.y1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(uv3Var.s1);
            uv3Var.K0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            uv3Var.b.setTranslationY(0.0f);
            return null;
        }
        uv3Var.I1 = true;
        w2dVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - uv3Var.Q();
        iArr[1] = (int) (iArr[1] - uv3Var.b.getTranslationY());
        TextureView textureView2 = w2dVar.getTextureView();
        ImageView textureImageView = w2dVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(uv3Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(uv3Var.Z, sn.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new mn2(this, (byte) 15));
        animatorSet.start();
        return null;
    }

    @Override // t2d
    public final void g(w2d w2dVar, boolean z) {
        Activity activity = this.a.s1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // t2d
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // t2d
    public final boolean i() {
        return true;
    }

    @Override // t2d
    public final void d(float f) {
    }
}
