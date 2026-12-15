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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class o54 extends vg9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ p54 c;

    /* JADX WARN: Multi-variable type inference failed */
    public o54(p54 p54Var, int i) {
        this.c = p54Var;
        this.a = i;
    }

    @Override // vg9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        d54 d54Var;
        int i2;
        final p54 p54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = p54Var.S0;
        bh9 bh9Var = recyclerView.getLayoutManager().e;
        if (bh9Var != null && bh9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (p54Var.K0) {
                    p54Var.K0 = false;
                }
                if (b == 0) {
                    d54Var = p54Var.H0;
                } else if (b == 1) {
                    d54Var = p54Var.W;
                } else {
                    if (b != 2) {
                        hi6.j(qs9.j(b, "Unexpected argument: "));
                        return;
                    }
                    d54Var = p54Var.p0;
                }
                if (d54Var != null) {
                    d54Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (p54Var.U0 == null) {
                    i34 i34Var = new i34(p54Var, p54Var.d1, p54Var.u1.a(), p54Var.u1.f(), (byte) 0);
                    p54Var.U0 = i34Var;
                    i34Var.a();
                }
                p54Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = p54Var.R0;
            q44 q44Var = p54Var.u1;
            if ((q44Var == null || !q44Var.z()) && b != 0) {
                float O = bm.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    eg9 w = p54Var.w(b);
                    int M = bm.M(b == 1 ? 38.0f : 48.0f);
                    fh9 M2 = w.M(0);
                    if (M2 != null) {
                        int bottom = M2.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / p54Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            p54Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = p54Var.x(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        p54Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        p54Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: m24
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                p54.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (p54Var.K0) {
            p54Var.K0 = false;
        }
        this.b = false;
    }

    @Override // vg9
    public void b(RecyclerView recyclerView, int i, int i2) {
        p54 p54Var = this.c;
        byte b = this.a;
        p54Var.m(b);
        p54Var.o(b, i2);
        if (b == 0) {
            p54Var.n(false);
        } else if (b == 1) {
            p54Var.h(false);
        } else if (b == 2) {
            p54Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = p54Var.n;
        if (SystemClock.elapsedRealtime() - p54Var.D2 >= ViewConfiguration.getTapTimeout()) {
            p54Var.I += f;
            int M = p54Var.h.getCurrentItem() == 0 ? bm.M(38.0f) : bm.M(48.0f);
            float f2 = p54Var.I;
            if (f2 >= M) {
                p54Var.M(false);
                return;
            }
            if (f2 <= (-M)) {
                p54Var.M(true);
            } else {
                if ((frameLayout.getTag() != null || p54Var.I >= 0.0f) && (frameLayout.getTag() == null || p54Var.I <= 0.0f)) {
                    return;
                }
                p54Var.I = 0.0f;
            }
        }
    }
}
