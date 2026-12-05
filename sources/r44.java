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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class r44 extends ke9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ s44 c;

    /* JADX WARN: Multi-variable type inference failed */
    public r44(s44 s44Var, int i) {
        this.c = s44Var;
        this.a = i;
    }

    @Override // ke9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        g44 g44Var;
        int i2;
        final s44 s44Var = this.c;
        ObjectAnimator[] objectAnimatorArr = s44Var.S0;
        qe9 qe9Var = recyclerView.getLayoutManager().e;
        if (qe9Var != null && qe9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (s44Var.K0) {
                    s44Var.K0 = false;
                }
                if (b == 0) {
                    g44Var = s44Var.H0;
                } else if (b == 1) {
                    g44Var = s44Var.W;
                } else {
                    if (b != 2) {
                        zf6.i(io9.j(b, "Unexpected argument: "));
                        return;
                    }
                    g44Var = s44Var.p0;
                }
                if (g44Var != null) {
                    g44Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (s44Var.U0 == null) {
                    l24 l24Var = new l24(s44Var, s44Var.d1, s44Var.u1.a(), s44Var.u1.f(), (byte) 0);
                    s44Var.U0 = l24Var;
                    l24Var.a();
                }
                s44Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = s44Var.R0;
            t34 t34Var = s44Var.u1;
            if ((t34Var == null || !t34Var.z()) && b != 0) {
                float O = pl.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    td9 v = s44Var.v(b);
                    int M = pl.M(b == 1 ? 38.0f : 48.0f);
                    ue9 L = v.L(0);
                    if (L != null) {
                        int bottom = L.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / s44Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            s44Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = s44Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        s44Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        s44Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p14
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                s44.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (s44Var.K0) {
            s44Var.K0 = false;
        }
        this.b = false;
    }

    @Override // ke9
    public void b(RecyclerView recyclerView, int i, int i2) {
        s44 s44Var = this.c;
        byte b = this.a;
        s44Var.m(b);
        s44Var.o(b, i2);
        if (b == 0) {
            s44Var.n(false);
        } else if (b == 1) {
            s44Var.h(false);
        } else if (b == 2) {
            s44Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = s44Var.n;
        if (SystemClock.elapsedRealtime() - s44Var.D2 >= ViewConfiguration.getTapTimeout()) {
            s44Var.I += f;
            int M = s44Var.h.getCurrentItem() == 0 ? pl.M(38.0f) : pl.M(48.0f);
            float f2 = s44Var.I;
            if (f2 >= M) {
                s44Var.M(false);
                return;
            }
            if (f2 <= (-M)) {
                s44Var.M(true);
            } else {
                if ((frameLayout.getTag() != null || s44Var.I >= 0.0f) && (frameLayout.getTag() == null || s44Var.I <= 0.0f)) {
                    return;
                }
                s44Var.I = 0.0f;
            }
        }
    }
}
