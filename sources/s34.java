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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class s34 extends na9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ t34 c;

    /* JADX WARN: Multi-variable type inference failed */
    public s34(t34 t34Var, int i) {
        this.c = t34Var;
        this.a = i;
    }

    @Override // na9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        h34 h34Var;
        int i2;
        final t34 t34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = t34Var.S0;
        ta9 ta9Var = recyclerView.getLayoutManager().e;
        if (ta9Var != null && ta9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (t34Var.K0) {
                    t34Var.K0 = false;
                }
                if (b == 0) {
                    h34Var = t34Var.H0;
                } else if (b == 1) {
                    h34Var = t34Var.W;
                } else {
                    if (b != 2) {
                        no5.i(mk9.k(b, "Unexpected argument: "));
                        return;
                    }
                    h34Var = t34Var.p0;
                }
                if (h34Var != null) {
                    h34Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (t34Var.U0 == null) {
                    m14 m14Var = new m14(t34Var, t34Var.d1, t34Var.u1.a(), t34Var.u1.f(), (byte) 0);
                    t34Var.U0 = m14Var;
                    m14Var.a();
                }
                t34Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = t34Var.R0;
            u24 u24Var = t34Var.u1;
            if ((u24Var == null || !u24Var.z()) && b != 0) {
                float N = hm.N(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-N);
                if (f <= 0.0f || f >= 1.0f) {
                    u99 v = t34Var.v(b);
                    int L = hm.L(b == 1 ? 38.0f : 48.0f);
                    xa9 L2 = v.L(0);
                    if (L2 != null) {
                        int bottom = L2.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (L + i3)) / t34Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            t34Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = t34Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(N));
                        t34Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        t34Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q04
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                t34.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (t34Var.K0) {
            t34Var.K0 = false;
        }
        this.b = false;
    }

    @Override // na9
    public void b(RecyclerView recyclerView, int i, int i2) {
        t34 t34Var = this.c;
        byte b = this.a;
        t34Var.m(b);
        t34Var.o(b, i2);
        if (b == 0) {
            t34Var.n(false);
        } else if (b == 1) {
            t34Var.h(false);
        } else if (b == 2) {
            t34Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = t34Var.n;
        if (SystemClock.elapsedRealtime() - t34Var.D2 >= ViewConfiguration.getTapTimeout()) {
            t34Var.I += f;
            int L = t34Var.h.getCurrentItem() == 0 ? hm.L(38.0f) : hm.L(48.0f);
            float f2 = t34Var.I;
            if (f2 >= L) {
                t34Var.L(false);
                return;
            }
            if (f2 <= (-L)) {
                t34Var.L(true);
            } else {
                if ((frameLayout.getTag() != null || t34Var.I >= 0.0f) && (frameLayout.getTag() == null || t34Var.I <= 0.0f)) {
                    return;
                }
                t34Var.I = 0.0f;
            }
        }
    }
}
