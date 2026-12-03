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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class q44 extends ed9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ r44 c;

    /* JADX WARN: Multi-variable type inference failed */
    public q44(r44 r44Var, int i) {
        this.c = r44Var;
        this.a = i;
    }

    @Override // ed9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        f44 f44Var;
        int i2;
        final r44 r44Var = this.c;
        ObjectAnimator[] objectAnimatorArr = r44Var.S0;
        kd9 kd9Var = recyclerView.getLayoutManager().e;
        if (kd9Var != null && kd9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (r44Var.K0) {
                    r44Var.K0 = false;
                }
                if (b == 0) {
                    f44Var = r44Var.H0;
                } else if (b == 1) {
                    f44Var = r44Var.W;
                } else {
                    if (b != 2) {
                        nf6.i(cn9.k(b, "Unexpected argument: "));
                        return;
                    }
                    f44Var = r44Var.p0;
                }
                if (f44Var != null) {
                    f44Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (r44Var.U0 == null) {
                    k24 k24Var = new k24(r44Var, r44Var.d1, r44Var.u1.a(), r44Var.u1.f(), (byte) 0);
                    r44Var.U0 = k24Var;
                    k24Var.a();
                }
                r44Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = r44Var.R0;
            s34 s34Var = r44Var.u1;
            if ((s34Var == null || !s34Var.z()) && b != 0) {
                float O = ol.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    lc9 v = r44Var.v(b);
                    int M = ol.M(b == 1 ? 38.0f : 48.0f);
                    od9 L = v.L(0);
                    if (L != null) {
                        int bottom = L.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / r44Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            r44Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = r44Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        r44Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        r44Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o14
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                r44.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (r44Var.K0) {
            r44Var.K0 = false;
        }
        this.b = false;
    }

    @Override // ed9
    public void b(RecyclerView recyclerView, int i, int i2) {
        r44 r44Var = this.c;
        byte b = this.a;
        r44Var.m(b);
        r44Var.o(b, i2);
        if (b == 0) {
            r44Var.n(false);
        } else if (b == 1) {
            r44Var.h(false);
        } else if (b == 2) {
            r44Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = r44Var.n;
        if (SystemClock.elapsedRealtime() - r44Var.D2 >= ViewConfiguration.getTapTimeout()) {
            r44Var.I += f;
            int M = r44Var.h.getCurrentItem() == 0 ? ol.M(38.0f) : ol.M(48.0f);
            float f2 = r44Var.I;
            if (f2 >= M) {
                r44Var.M(false);
                return;
            }
            if (f2 <= (-M)) {
                r44Var.M(true);
            } else {
                if ((frameLayout.getTag() != null || r44Var.I >= 0.0f) && (frameLayout.getTag() == null || r44Var.I <= 0.0f)) {
                    return;
                }
                r44Var.I = 0.0f;
            }
        }
    }
}
