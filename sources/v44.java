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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class v44 extends ue9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ w44 c;

    /* JADX WARN: Multi-variable type inference failed */
    public v44(w44 w44Var, int i) {
        this.c = w44Var;
        this.a = i;
    }

    @Override // ue9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        k44 k44Var;
        int i2;
        final w44 w44Var = this.c;
        ObjectAnimator[] objectAnimatorArr = w44Var.S0;
        af9 af9Var = recyclerView.getLayoutManager().e;
        if (af9Var != null && af9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (w44Var.K0) {
                    w44Var.K0 = false;
                }
                if (b == 0) {
                    k44Var = w44Var.H0;
                } else if (b == 1) {
                    k44Var = w44Var.W;
                } else {
                    if (b != 2) {
                        eg6.i(to9.k(b, "Unexpected argument: "));
                        return;
                    }
                    k44Var = w44Var.p0;
                }
                if (k44Var != null) {
                    k44Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (w44Var.U0 == null) {
                    p24 p24Var = new p24(w44Var, w44Var.d1, w44Var.u1.a(), w44Var.u1.f(), (byte) 0);
                    w44Var.U0 = p24Var;
                    p24Var.a();
                }
                w44Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = w44Var.R0;
            x34 x34Var = w44Var.u1;
            if ((x34Var == null || !x34Var.z()) && b != 0) {
                float O = ul.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    ce9 w = w44Var.w(b);
                    int M = ul.M(b == 1 ? 38.0f : 48.0f);
                    ef9 L = w.L(0);
                    if (L != null) {
                        int bottom = L.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / w44Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            w44Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = w44Var.x(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        w44Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        w44Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t14
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                w44.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (w44Var.K0) {
            w44Var.K0 = false;
        }
        this.b = false;
    }

    @Override // ue9
    public void b(RecyclerView recyclerView, int i, int i2) {
        w44 w44Var = this.c;
        byte b = this.a;
        w44Var.m(b);
        w44Var.o(b, i2);
        if (b == 0) {
            w44Var.n(false);
        } else if (b == 1) {
            w44Var.h(false);
        } else if (b == 2) {
            w44Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = w44Var.n;
        if (SystemClock.elapsedRealtime() - w44Var.D2 >= ViewConfiguration.getTapTimeout()) {
            w44Var.I += f;
            int M = w44Var.h.getCurrentItem() == 0 ? ul.M(38.0f) : ul.M(48.0f);
            float f2 = w44Var.I;
            if (f2 >= M) {
                w44Var.M(false);
                return;
            }
            if (f2 <= (-M)) {
                w44Var.M(true);
            } else {
                if ((frameLayout.getTag() != null || w44Var.I >= 0.0f) && (frameLayout.getTag() == null || w44Var.I <= 0.0f)) {
                    return;
                }
                w44Var.I = 0.0f;
            }
        }
    }
}
