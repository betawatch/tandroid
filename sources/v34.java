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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class v34 extends pc9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ w34 c;

    /* JADX WARN: Multi-variable type inference failed */
    public v34(w34 w34Var, int i) {
        this.c = w34Var;
        this.a = i;
    }

    @Override // pc9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        k34 k34Var;
        int i2;
        final w34 w34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = w34Var.S0;
        vc9 vc9Var = recyclerView.getLayoutManager().e;
        if (vc9Var != null && vc9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (w34Var.K0) {
                    w34Var.K0 = false;
                }
                if (b == 0) {
                    k34Var = w34Var.H0;
                } else if (b == 1) {
                    k34Var = w34Var.W;
                } else {
                    if (b != 2) {
                        te6.i(nm9.j(b, "Unexpected argument: "));
                        return;
                    }
                    k34Var = w34Var.p0;
                }
                if (k34Var != null) {
                    k34Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (w34Var.U0 == null) {
                    p14 p14Var = new p14(w34Var, w34Var.d1, w34Var.u1.a(), w34Var.u1.f(), (byte) 0);
                    w34Var.U0 = p14Var;
                    p14Var.a();
                }
                w34Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = w34Var.R0;
            x24 x24Var = w34Var.u1;
            if ((x24Var == null || !x24Var.z()) && b != 0) {
                float O = gl.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    ub9 w = w34Var.w(b);
                    int M = gl.M(b == 1 ? 38.0f : 48.0f);
                    zc9 L = w.L(0);
                    if (L != null) {
                        int bottom = L.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / w34Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            w34Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = w34Var.x(b);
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
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t04
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                w34.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            }
                        });
                        objectAnimatorArr[b].setDuration(200L);
                    } else {
                        objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                    }
                    objectAnimatorArr[b].start();
                }
            }
        }
        if (w34Var.K0) {
            w34Var.K0 = false;
        }
        this.b = false;
    }

    @Override // pc9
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
        if (SystemClock.elapsedRealtime() - w34Var.D2 >= ViewConfiguration.getTapTimeout()) {
            w34Var.I += f;
            int M = w34Var.h.getCurrentItem() == 0 ? gl.M(38.0f) : gl.M(48.0f);
            float f2 = w34Var.I;
            if (f2 >= M) {
                w34Var.M(false);
                return;
            }
            if (f2 <= (-M)) {
                w34Var.M(true);
            } else {
                if ((frameLayout.getTag() != null || w34Var.I >= 0.0f) && (frameLayout.getTag() == null || w34Var.I <= 0.0f)) {
                    return;
                }
                w34Var.I = 0.0f;
            }
        }
    }
}
