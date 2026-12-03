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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jx3 implements w4d {
    public final /* synthetic */ mx3 a;

    public jx3(mx3 mx3Var) {
        this.a = mx3Var;
    }

    @Override // w4d
    public final void a(boolean z, s4d s4dVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.o1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
            }
            mx3 mx3Var = this.a;
            if (z2) {
                mx3Var.setOnShowListener(mx3Var.H1);
                jb9 B0 = this.a.B0(false, f);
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
                mx3Var.y0();
            }
            mx3 mx3Var2 = this.a;
            mx3Var2.d0 = true;
            mx3Var2.show();
            if (z2) {
                mx3 mx3Var3 = this.a;
                mx3Var3.F1 = 4;
                mx3Var3.Y.setAlpha(1);
                this.a.b.setTranslationY(pl.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        mx3 mx3Var4 = this.a;
        if (mx3Var4.o1 != null) {
            try {
                mx3Var4.b.setSystemUiVisibility(0);
                mx3 mx3Var5 = this.a;
                int i = mx3Var5.B1;
                if (i != -2) {
                    mx3Var5.o1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        if (this.a.k1.getVisibility() == 0) {
            this.a.b.setTranslationY(pl.M(10.0f) + r0.getMeasuredHeight());
            this.a.Y.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        mx3 mx3Var6 = this.a;
        if (!z2) {
            if (mx3Var6.k1.getVisibility() == 0) {
                this.a.k1.setAlpha(1.0f);
                this.a.k1.setVisibility(4);
            }
            s4dVar.run();
            this.a.E();
            return;
        }
        TextureView textureView2 = mx3Var6.i1.getTextureView();
        View controlsView = this.a.i1.getControlsView();
        ImageView textureImageView2 = this.a.i1.getTextureImageView();
        jb9 B02 = this.a.B0(true, f);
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
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, pl.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.Y, go.d, 0);
        FrameLayout frameLayout = this.a.k1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new v5(this, s4dVar, (byte) 19));
        animatorSet.start();
    }

    @Override // w4d
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        mx3 mx3Var = this.a;
        Activity activity = mx3Var.o1;
        FrameLayout frameLayout = mx3Var.k1;
        if (!z) {
            frameLayout.setVisibility(4);
            mx3Var.C1 = false;
            if (activity == null) {
                return null;
            }
            try {
                mx3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(mx3Var.B1);
                return null;
            } catch (Exception e) {
                ve4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(mx3Var.i1.getAspectRatioView());
        mx3Var.D1 = false;
        mx3Var.C1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            mx3Var.B1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            mx3Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            ve4.g(e2, true);
            return null;
        }
    }

    @Override // w4d
    public final void c() {
        mx3 mx3Var = this.a;
        if (mx3Var.i1.f()) {
            mx3Var.E();
        }
    }

    @Override // w4d
    public final void e() {
        mx3 mx3Var = this.a;
        ix3 ix3Var = mx3Var.h1;
        ix3Var.setVisibility(0);
        mx3Var.p1.setVisibility(0);
        mx3Var.q1.setVisibility(4);
        ix3Var.setKeepScreenOn(true);
        z4d z4dVar = mx3Var.i1;
        z4dVar.setVisibility(4);
        z4dVar.getControlsView().setVisibility(4);
        z4dVar.getTextureView().setVisibility(4);
        if (z4dVar.getTextureImageView() != null) {
            z4dVar.getTextureImageView().setVisibility(4);
        }
        mx3Var.i1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            ix3Var.loadUrl(mx3Var.A1, hashMap);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // w4d
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        mx3 mx3Var = this.a;
        z4d z4dVar = mx3Var.i1;
        int[] iArr = mx3Var.u1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(mx3Var.o1);
            mx3Var.E0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            mx3Var.b.setTranslationY(0.0f);
            return null;
        }
        mx3Var.E1 = true;
        z4dVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - mx3Var.M();
        iArr[1] = (int) (iArr[1] - mx3Var.b.getTranslationY());
        TextureView textureView2 = z4dVar.getTextureView();
        ImageView textureImageView = z4dVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(mx3Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(mx3Var.Y, go.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new fi2(this, (byte) 17));
        animatorSet.start();
        return null;
    }

    @Override // w4d
    public final void g(z4d z4dVar, boolean z) {
        Activity activity = this.a.o1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // w4d
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // w4d
    public final boolean i() {
        return true;
    }

    @Override // w4d
    public final void d(float f) {
    }
}
