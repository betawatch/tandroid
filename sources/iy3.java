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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class iy3 implements qcd {
    public final /* synthetic */ ly3 a;

    public iy3(ly3 ly3Var) {
        this.a = ly3Var;
    }

    @Override // qcd
    public final void a(boolean z, mcd mcdVar, float f, boolean z2) {
        if (!z) {
            if (a.x) {
                try {
                    this.a.o1.startService(new Intent(a.b, (Class<?>) BringAppForegroundService.class));
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
            }
            ly3 ly3Var = this.a;
            if (z2) {
                ly3Var.setOnShowListener(ly3Var.H1);
                yg9 C0 = this.a.C0(false, f);
                TextureView textureView = this.a.i1.getTextureView();
                ImageView textureImageView = this.a.i1.getTextureImageView();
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
                ly3Var.z0();
            }
            ly3 ly3Var2 = this.a;
            ly3Var2.d0 = true;
            ly3Var2.show();
            if (z2) {
                ly3 ly3Var3 = this.a;
                ly3Var3.F1 = 4;
                ly3Var3.Y.setAlpha(1);
                this.a.b.setTranslationY(bm.M(10.0f) + r0.getMeasuredHeight());
                return;
            }
            return;
        }
        ly3 ly3Var4 = this.a;
        if (ly3Var4.o1 != null) {
            try {
                ly3Var4.b.setSystemUiVisibility(0);
                ly3 ly3Var5 = this.a;
                int i = ly3Var5.B1;
                if (i != -2) {
                    ly3Var5.o1.setRequestedOrientation(i);
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        if (this.a.k1.getVisibility() == 0) {
            this.a.b.setTranslationY(bm.M(10.0f) + r0.getMeasuredHeight());
            this.a.Y.setAlpha(0);
        }
        this.a.setOnShowListener(null);
        ly3 ly3Var6 = this.a;
        if (!z2) {
            if (ly3Var6.k1.getVisibility() == 0) {
                this.a.k1.setAlpha(1.0f);
                this.a.k1.setVisibility(4);
            }
            mcdVar.run();
            this.a.E();
            return;
        }
        TextureView textureView2 = ly3Var6.i1.getTextureView();
        View controlsView = this.a.i1.getControlsView();
        ImageView textureImageView2 = this.a.i1.getTextureImageView();
        yg9 C02 = this.a.C0(true, f);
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
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.a.b, (Property<ViewGroup, Float>) property4, bm.M(10.0f) + r2.getMeasuredHeight());
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.a.Y, to.d, 0);
        FrameLayout frameLayout = this.a.k1;
        Property property5 = View.ALPHA;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ofFloat9, ofInt, ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property5, 0.0f), ObjectAnimator.ofFloat(controlsView, (Property<View, Float>) property5, 0.0f));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new v5(this, mcdVar, (byte) 21));
        animatorSet.start();
    }

    @Override // qcd
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        ly3 ly3Var = this.a;
        Activity activity = ly3Var.o1;
        FrameLayout frameLayout = ly3Var.k1;
        if (!z) {
            frameLayout.setVisibility(4);
            ly3Var.C1 = false;
            if (activity == null) {
                return null;
            }
            try {
                ly3Var.b.setSystemUiVisibility(0);
                activity.setRequestedOrientation(ly3Var.B1);
                return null;
            } catch (Exception e) {
                zf4.g(e, true);
                return null;
            }
        }
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        frameLayout.addView(ly3Var.i1.getAspectRatioView());
        ly3Var.D1 = false;
        ly3Var.C1 = z2;
        if (activity == null) {
            return null;
        }
        try {
            ly3Var.B1 = activity.getRequestedOrientation();
            if (z2) {
                if (((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation() == 3) {
                    activity.setRequestedOrientation(8);
                } else {
                    activity.setRequestedOrientation(0);
                }
            }
            ly3Var.b.setSystemUiVisibility(1028);
            return null;
        } catch (Exception e2) {
            zf4.g(e2, true);
            return null;
        }
    }

    @Override // qcd
    public final void c() {
        ly3 ly3Var = this.a;
        if (ly3Var.i1.f()) {
            ly3Var.E();
        }
    }

    @Override // qcd
    public final void e() {
        ly3 ly3Var = this.a;
        hy3 hy3Var = ly3Var.h1;
        hy3Var.setVisibility(0);
        ly3Var.p1.setVisibility(0);
        ly3Var.q1.setVisibility(4);
        hy3Var.setKeepScreenOn(true);
        tcd tcdVar = ly3Var.i1;
        tcdVar.setVisibility(4);
        tcdVar.getControlsView().setVisibility(4);
        tcdVar.getTextureView().setVisibility(4);
        if (tcdVar.getTextureImageView() != null) {
            tcdVar.getTextureImageView().setVisibility(4);
        }
        ly3Var.i1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            hy3Var.loadUrl(ly3Var.A1, hashMap);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // qcd
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        ly3 ly3Var = this.a;
        tcd tcdVar = ly3Var.i1;
        int[] iArr = ly3Var.u1;
        if (z) {
            view.setTranslationY(0.0f);
            TextureView textureView = new TextureView(ly3Var.o1);
            ly3Var.F0(textureView, i, i2);
            return textureView;
        }
        if (!z2) {
            ly3Var.b.setTranslationY(0.0f);
            return null;
        }
        ly3Var.E1 = true;
        tcdVar.getAspectRatioView().getLocationInWindow(iArr);
        iArr[0] = iArr[0] - ly3Var.M();
        iArr[1] = (int) (iArr[1] - ly3Var.b.getTranslationY());
        TextureView textureView2 = tcdVar.getTextureView();
        ImageView textureImageView = tcdVar.getTextureImageView();
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property, 1.0f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property2, 1.0f);
        Property property3 = View.TRANSLATION_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property3, iArr[0]);
        Property property4 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(textureImageView, (Property<ImageView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property2, 1.0f), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property3, iArr[0]), ObjectAnimator.ofFloat(textureView2, (Property<TextureView, Float>) property4, iArr[1]), ObjectAnimator.ofFloat(ly3Var.b, (Property<ViewGroup, Float>) property4, 0.0f), ObjectAnimator.ofInt(ly3Var.Y, to.d, 51));
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(250L);
        animatorSet.addListener(new zi2(this, (byte) 17));
        animatorSet.start();
        return null;
    }

    @Override // qcd
    public final void g(tcd tcdVar, boolean z) {
        Activity activity = this.a.o1;
        if (z) {
            try {
                activity.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        try {
            activity.getWindow().clearFlags(128);
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override // qcd
    public final ViewGroup h() {
        return this.a.c;
    }

    @Override // qcd
    public final boolean i() {
        return true;
    }

    @Override // qcd
    public final void d(float f) {
    }
}
