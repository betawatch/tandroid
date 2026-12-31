// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class v34 extends hc9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ w34 c;

    /* JADX WARN: Multi-variable type inference failed */
    public v34(w34 w34Var, int i) {
        this.c = w34Var;
        this.a = i;
    }

    @Override // hc9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        o14 o14Var;
        int i2;
        final w34 w34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = w34Var.V0;
        nc9 nc9Var = recyclerView.getLayoutManager().e;
        if (nc9Var != null && nc9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (w34Var.N0) {
                    w34Var.N0 = false;
                }
                if (b == 0) {
                    o14Var = w34Var.K0;
                } else if (b == 1) {
                    o14Var = w34Var.c0;
                } else {
                    if (b != 2) {
                        qf6.j(loa.k(b, "Unexpected argument: "));
                        return;
                    }
                    o14Var = w34Var.s0;
                }
                if (o14Var != null) {
                    o14Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (w34Var.X0 == null) {
                    z14 z14Var = new z14(w34Var, w34Var.g1, w34Var.x1.a(), w34Var.x1.d(), (byte) 0);
                    w34Var.X0 = z14Var;
                    z14Var.a();
                }
                w34Var.X0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = w34Var.U0;
            a34 a34Var = w34Var.x1;
            if ((a34Var == null || !a34Var.y()) && b != 0) {
                float O = pm.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    rb9 v = w34Var.v(b);
                    int M = pm.M(b == 1 ? 38.0f : 48.0f);
                    rc9 N = v.N(0);
                    if (N != null) {
                        int bottom = N.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / w34Var.f1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            w34Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = w34Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        w34Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        w34Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: l14
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                w34.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            }
                        });
                        objectAnimatorArr[b].setDuration(200L);
                    } else {
                        objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                    }
                    objectAnimatorArr[b].start();
                }
            }
        }
        if (w34Var.N0) {
            w34Var.N0 = false;
        }
        this.b = false;
    }

    @Override // hc9
    public void b(RecyclerView recyclerView, int i, int i2) {
        w34 w34Var = this.c;
        byte b = this.a;
        w34Var.m(b);
        w34Var.o(b, i2);
        if (b == 0) {
            w34Var.n(false);
        } else if (b == 1) {
            w34Var.h(false);
        } else if (b == 2) {
            w34Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = w34Var.n;
        if (SystemClock.elapsedRealtime() - w34Var.F2 >= ViewConfiguration.getTapTimeout()) {
            w34Var.L += f;
            int M = w34Var.h.getCurrentItem() == 0 ? pm.M(38.0f) : pm.M(48.0f);
            float f2 = w34Var.L;
            if (f2 >= M) {
                w34Var.K(false);
                return;
            }
            if (f2 <= (-M)) {
                w34Var.K(true);
            } else {
                if ((frameLayout.getTag() != null || w34Var.L >= 0.0f) && (frameLayout.getTag() == null || w34Var.L <= 0.0f)) {
                    return;
                }
                w34Var.L = 0.0f;
            }
        }
    }
}
