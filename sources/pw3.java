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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pw3 implements w3d {
    public final /* synthetic */ sw3 a;

    public pw3(sw3 sw3Var) {
        this.a = sw3Var;
    }

    @Override // w3d
    public final void a(boolean z, s3d s3dVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.o1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    ae4.g(th, true);
                }
            }
            sw3 sw3Var = this.a;
            if (z2) {
                sw3Var.setOnShowListener(sw3Var.H1);
                qa9 B0 = this.a.B0(false, f);
                TextureView textureView = this.a.i1.getTextureView();
                ImageView textureImageView = this.a.i1.getTextureImageView();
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
                sw3Var.y0();
            }
            sw3 sw3Var2 = this.a;
            sw3Var2.d0 = true;
            sw3Var2.show();
            if (z2) {
                sw3 sw3Var3 = this.a;
                sw3Var3.F1 = 4;
                sw3Var3.Y.setAlpha(1);
                this.a.b.setTranslationY(gl.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        sw3 sw3Var4 = this.a;
        if (sw3Var4.o1 != null) {
            try {
                sw3Var4.b.setSystemUiVisibility(0);
                sw3 sw3Var5 = this.a;
                int i = sw3Var5.B1;
                if (i != -2) {
                    sw3Var5.o1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        if (this.a.k1.getVisibility() == 0) {
            this.a.b.setTranslationY(gl.M(10.0f) + r0.getMeasuredHeight());
            this.a.Y.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        sw3 sw3Var6 = this.a;
        if (!z2) {
            if (sw3Var6.k1.getVisibility() == 0) {
                this.a.k1.setAlpha(1.0f);
                this.a.k1.setVisibility(4);
            }
            s3dVar.run();
            this.a.F();
            return;
        }
        TextureView textureView2 = sw3Var6.i1.getTextureView();
        View controlsView = this.a.i1.getControlsView();
        ImageView textureImageView2 = this.a.i1.getTextureImageView();
        qa9 B02 = this.a.B0(true, f);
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
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, gl.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.Y, rn.d, 0);
        FrameLayout frameLayout = this.a.k1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new v5(this, s3dVar, (byte) 19));
        animatorSet.start();
    }

    @Override // w3d
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        sw3 sw3Var = this.a;
        Activity activity = sw3Var.o1;
        FrameLayout frameLayout = sw3Var.k1;
        if (!z) {
            frameLayout.setVisibility(4);
            sw3Var.C1 = false;
            if (activity == null) {
                return null;
            }
            try {
                sw3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(sw3Var.B1);
                return null;
            } catch (Exception e) {
                ae4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(sw3Var.i1.getAspectRatioView());
        sw3Var.D1 = false;
        sw3Var.C1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            sw3Var.B1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            sw3Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            ae4.g(e2, true);
            return null;
        }
    }

    @Override // w3d
    public final void c() {
        sw3 sw3Var = this.a;
        if (sw3Var.i1.f()) {
            sw3Var.F();
        }
    }

    @Override // w3d
    public final void e() {
        sw3 sw3Var = this.a;
        ow3 ow3Var = sw3Var.h1;
        ow3Var.setVisibility(0);
        sw3Var.p1.setVisibility(0);
        sw3Var.q1.setVisibility(4);
        ow3Var.setKeepScreenOn(true);
        z3d z3dVar = sw3Var.i1;
        z3dVar.setVisibility(4);
        z3dVar.getControlsView().setVisibility(4);
        z3dVar.getTextureView().setVisibility(4);
        if (z3dVar.getTextureImageView() != null) {
            z3dVar.getTextureImageView().setVisibility(4);
        }
        sw3Var.i1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            ow3Var.loadUrl(sw3Var.A1, hashMap);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // w3d
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        sw3 sw3Var = this.a;
        z3d z3dVar = sw3Var.i1;
        int[] iArr = sw3Var.u1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(sw3Var.o1);
            sw3Var.E0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            sw3Var.b.setTranslationY(0.0f);
            return null;
        }
        sw3Var.E1 = true;
        z3dVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - sw3Var.M();
        iArr[1] = (int) (iArr[1] - sw3Var.b.getTranslationY());
        TextureView textureView2 = z3dVar.getTextureView();
        ImageView textureImageView = z3dVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(sw3Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(sw3Var.Y, rn.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new rh2(this, (byte) 17));
        animatorSet.start();
        return null;
    }

    @Override // w3d
    public final void g(z3d z3dVar, boolean z) {
        Activity activity = this.a.o1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                ae4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override // w3d
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // w3d
    public final boolean i() {
        return true;
    }

    @Override // w3d
    public final void d(float f) {
    }
}
