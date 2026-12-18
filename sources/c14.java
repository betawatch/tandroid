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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c14 implements sjd {
    public final /* synthetic */ f14 a;

    public c14(f14 f14Var) {
        this.a = f14Var;
    }

    @Override // sjd
    public final void a(boolean z, ojd ojdVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.r1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
            f14 f14Var = this.a;
            if (z2) {
                f14Var.setOnShowListener(f14Var.K1);
                yl9 B0 = this.a.B0(false, f);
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
                f14Var.x0();
            }
            f14 f14Var2 = this.a;
            f14Var2.g0 = true;
            f14Var2.show();
            if (z2) {
                f14 f14Var3 = this.a;
                f14Var3.I1 = 4;
                f14Var3.b0.setAlpha(1);
                this.a.b.setTranslationY(cm.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        f14 f14Var4 = this.a;
        if (f14Var4.r1 != null) {
            try {
                f14Var4.b.setSystemUiVisibility(0);
                f14 f14Var5 = this.a;
                int i = f14Var5.E1;
                if (i != -2) {
                    f14Var5.r1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        if (this.a.n1.getVisibility() == 0) {
            this.a.b.setTranslationY(cm.M(10.0f) + r0.getMeasuredHeight());
            this.a.b0.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        f14 f14Var6 = this.a;
        if (!z2) {
            if (f14Var6.n1.getVisibility() == 0) {
                this.a.n1.setAlpha(1.0f);
                this.a.n1.setVisibility(4);
            }
            ojdVar.run();
            this.a.C();
            return;
        }
        TextureView textureView2 = f14Var6.l1.getTextureView();
        View controlsView = this.a.l1.getControlsView();
        ImageView textureImageView2 = this.a.l1.getTextureImageView();
        yl9 B02 = this.a.B0(true, f);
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
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, cm.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.b0, uo.d, 0);
        FrameLayout frameLayout = this.a.n1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new v5(this, ojdVar, (byte) 21));
        animatorSet.start();
    }

    @Override // sjd
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        f14 f14Var = this.a;
        Activity activity = f14Var.r1;
        FrameLayout frameLayout = f14Var.n1;
        if (!z) {
            frameLayout.setVisibility(4);
            f14Var.F1 = false;
            if (activity == null) {
                return null;
            }
            try {
                f14Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(f14Var.E1);
                return null;
            } catch (Exception e) {
                pj4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(f14Var.l1.getAspectRatioView());
        f14Var.G1 = false;
        f14Var.F1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            f14Var.E1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            f14Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            pj4.g(e2, true);
            return null;
        }
    }

    @Override // sjd
    public final void c() {
        f14 f14Var = this.a;
        if (f14Var.l1.f()) {
            f14Var.C();
        }
    }

    @Override // sjd
    public final void e() {
        f14 f14Var = this.a;
        b14 b14Var = f14Var.k1;
        b14Var.setVisibility(0);
        f14Var.s1.setVisibility(0);
        f14Var.t1.setVisibility(4);
        b14Var.setKeepScreenOn(true);
        vjd vjdVar = f14Var.l1;
        vjdVar.setVisibility(4);
        vjdVar.getControlsView().setVisibility(4);
        vjdVar.getTextureView().setVisibility(4);
        if (vjdVar.getTextureImageView() != null) {
            vjdVar.getTextureImageView().setVisibility(4);
        }
        f14Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            b14Var.loadUrl(f14Var.D1, hashMap);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // sjd
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        f14 f14Var = this.a;
        vjd vjdVar = f14Var.l1;
        int[] iArr = f14Var.x1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(f14Var.r1);
            f14Var.E0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            f14Var.b.setTranslationY(0.0f);
            return null;
        }
        f14Var.H1 = true;
        vjdVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - f14Var.K();
        iArr[1] = (int) (iArr[1] - f14Var.b.getTranslationY());
        TextureView textureView2 = vjdVar.getTextureView();
        ImageView textureImageView = vjdVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(f14Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(f14Var.b0, uo.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new bk2(this, (byte) 18));
        animatorSet.start();
        return null;
    }

    @Override // sjd
    public final void g(vjd vjdVar, boolean z) {
        Activity activity = this.a.r1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // sjd
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // sjd
    public final boolean i() {
        return true;
    }

    @Override // sjd
    public final void d(float f) {
    }
}
