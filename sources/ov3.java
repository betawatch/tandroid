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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ov3 implements b1d {
    public final /* synthetic */ rv3 a;

    public ov3(rv3 rv3Var) {
        this.a = rv3Var;
    }

    @Override // b1d
    public final void a(boolean z, x0d x0dVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.s1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    yc4.g(th, true);
                }
            }
            rv3 rv3Var = this.a;
            if (z2) {
                rv3Var.setOnShowListener(rv3Var.L1);
                i89 H0 = this.a.H0(false, f);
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
                rv3Var.E0();
            }
            rv3 rv3Var2 = this.a;
            rv3Var2.f0 = true;
            rv3Var2.show();
            if (z2) {
                rv3 rv3Var3 = this.a;
                rv3Var3.J1 = 4;
                rv3Var3.Z.setAlpha(1);
                this.a.b.setTranslationY(gl.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        rv3 rv3Var4 = this.a;
        if (rv3Var4.s1 != null) {
            try {
                rv3Var4.b.setSystemUiVisibility(0);
                rv3 rv3Var5 = this.a;
                int i = rv3Var5.F1;
                if (i != -2) {
                    rv3Var5.s1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        if (this.a.o1.getVisibility() == 0) {
            this.a.b.setTranslationY(gl.M(10.0f) + r0.getMeasuredHeight());
            this.a.Z.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        rv3 rv3Var6 = this.a;
        if (!z2) {
            if (rv3Var6.o1.getVisibility() == 0) {
                this.a.o1.setAlpha(1.0f);
                this.a.o1.setVisibility(4);
            }
            x0dVar.run();
            this.a.H();
            return;
        }
        TextureView textureView2 = rv3Var6.m1.getTextureView();
        View controlsView = this.a.m1.getControlsView();
        ImageView textureImageView2 = this.a.m1.getTextureImageView();
        i89 H02 = this.a.H0(true, f);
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
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, gl.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.Z, rn.d, 0);
        FrameLayout frameLayout = this.a.o1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new v5(this, x0dVar, (byte) 19));
        animatorSet.start();
    }

    @Override // b1d
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        rv3 rv3Var = this.a;
        Activity activity = rv3Var.s1;
        FrameLayout frameLayout = rv3Var.o1;
        if (!z) {
            frameLayout.setVisibility(4);
            rv3Var.G1 = false;
            if (activity == null) {
                return null;
            }
            try {
                rv3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(rv3Var.F1);
                return null;
            } catch (Exception e) {
                yc4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(rv3Var.m1.getAspectRatioView());
        rv3Var.H1 = false;
        rv3Var.G1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            rv3Var.F1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            rv3Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            yc4.g(e2, true);
            return null;
        }
    }

    @Override // b1d
    public final void c() {
        rv3 rv3Var = this.a;
        if (rv3Var.m1.f()) {
            rv3Var.H();
        }
    }

    @Override // b1d
    public final void e() {
        rv3 rv3Var = this.a;
        nv3 nv3Var = rv3Var.l1;
        nv3Var.setVisibility(0);
        rv3Var.t1.setVisibility(0);
        rv3Var.u1.setVisibility(4);
        nv3Var.setKeepScreenOn(true);
        e1d e1dVar = rv3Var.m1;
        e1dVar.setVisibility(4);
        e1dVar.getControlsView().setVisibility(4);
        e1dVar.getTextureView().setVisibility(4);
        if (e1dVar.getTextureImageView() != null) {
            e1dVar.getTextureImageView().setVisibility(4);
        }
        rv3Var.m1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            nv3Var.loadUrl(rv3Var.E1, hashMap);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // b1d
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        rv3 rv3Var = this.a;
        e1d e1dVar = rv3Var.m1;
        int[] iArr = rv3Var.y1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(rv3Var.s1);
            rv3Var.K0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            rv3Var.b.setTranslationY(0.0f);
            return null;
        }
        rv3Var.I1 = true;
        e1dVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - rv3Var.Q();
        iArr[1] = (int) (iArr[1] - rv3Var.b.getTranslationY());
        TextureView textureView2 = e1dVar.getTextureView();
        ImageView textureImageView = e1dVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(rv3Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(rv3Var.Z, rn.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new ln2(this, (byte) 15));
        animatorSet.start();
        return null;
    }

    @Override // b1d
    public final void g(e1d e1dVar, boolean z) {
        Activity activity = this.a.s1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                yc4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override // b1d
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // b1d
    public final boolean i() {
        return true;
    }

    @Override // b1d
    public final void d(float f) {
    }
}
