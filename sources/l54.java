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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class l54 extends rg9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ m54 c;

    /* JADX WARN: Multi-variable type inference failed */
    public l54(m54 m54Var, int i) {
        this.c = m54Var;
        this.a = i;
    }

    @Override // rg9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        a54 a54Var;
        int i2;
        final m54 m54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = m54Var.S0;
        xg9 xg9Var = recyclerView.getLayoutManager().e;
        if (xg9Var != null && xg9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (m54Var.K0) {
                    m54Var.K0 = false;
                }
                if (b == 0) {
                    a54Var = m54Var.H0;
                } else if (b == 1) {
                    a54Var = m54Var.W;
                } else {
                    if (b != 2) {
                        ei6.j(ms9.j(b, "Unexpected argument: "));
                        return;
                    }
                    a54Var = m54Var.p0;
                }
                if (a54Var != null) {
                    a54Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (m54Var.U0 == null) {
                    f34 f34Var = new f34(m54Var, m54Var.d1, m54Var.u1.a(), m54Var.u1.f(), (byte) 0);
                    m54Var.U0 = f34Var;
                    f34Var.a();
                }
                m54Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = m54Var.R0;
            n44 n44Var = m54Var.u1;
            if ((n44Var == null || !n44Var.z()) && b != 0) {
                float O = bm.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    ag9 v = m54Var.v(b);
                    int M = bm.M(b == 1 ? 38.0f : 48.0f);
                    bh9 M2 = v.M(0);
                    if (M2 != null) {
                        int bottom = M2.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / m54Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            m54Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = m54Var.x(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        m54Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        m54Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j24
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                m54.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (m54Var.K0) {
            m54Var.K0 = false;
        }
        this.b = false;
    }

    @Override // rg9
    public void b(RecyclerView recyclerView, int i, int i2) {
        m54 m54Var = this.c;
        byte b = this.a;
        m54Var.m(b);
        m54Var.o(b, i2);
        if (b == 0) {
            m54Var.n(false);
        } else if (b == 1) {
            m54Var.h(false);
        } else if (b == 2) {
            m54Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = m54Var.n;
        if (SystemClock.elapsedRealtime() - m54Var.D2 >= ViewConfiguration.getTapTimeout()) {
            m54Var.I += f;
            int M = m54Var.h.getCurrentItem() == 0 ? bm.M(38.0f) : bm.M(48.0f);
            float f2 = m54Var.I;
            if (f2 >= M) {
                m54Var.M(false);
                return;
            }
            if (f2 <= (-M)) {
                m54Var.M(true);
            } else {
                if ((frameLayout.getTag() != null || m54Var.I >= 0.0f) && (frameLayout.getTag() == null || m54Var.I <= 0.0f)) {
                    return;
                }
                m54Var.I = 0.0f;
            }
        }
    }
}
