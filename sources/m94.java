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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class m94 extends lo9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ n94 c;

    /* JADX WARN: Multi-variable type inference failed */
    public m94(n94 n94Var, int i) {
        this.c = n94Var;
        this.a = i;
    }

    @Override // lo9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        b94 b94Var;
        int i2;
        final n94 n94Var = this.c;
        ObjectAnimator[] objectAnimatorArr = n94Var.V0;
        ro9 ro9Var = recyclerView.getLayoutManager().e;
        if (ro9Var != null && ro9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (n94Var.N0) {
                    n94Var.N0 = false;
                }
                if (b == 0) {
                    b94Var = n94Var.K0;
                } else if (b == 1) {
                    b94Var = n94Var.c0;
                } else {
                    if (b != 2) {
                        to6.k(bxb.i(b, "Unexpected argument: "));
                        return;
                    }
                    b94Var = n94Var.s0;
                }
                if (b94Var != null) {
                    b94Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (n94Var.X0 == null) {
                    h74 h74Var = new h74(n94Var, n94Var.g1, n94Var.x1.a(), n94Var.x1.f(), (byte) 0);
                    n94Var.X0 = h74Var;
                    h74Var.a();
                }
                n94Var.X0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = n94Var.U0;
            o84 o84Var = n94Var.x1;
            if ((o84Var == null || !o84Var.z()) && b != 0) {
                float O = cn.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    un9 v = n94Var.v(b);
                    int M = cn.M(b == 1 ? 38.0f : 48.0f);
                    vo9 N = v.N(0);
                    if (N != null) {
                        int bottom = N.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / n94Var.f1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            n94Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = n94Var.x(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        n94Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        n94Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: m64
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                n94.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (n94Var.N0) {
            n94Var.N0 = false;
        }
        this.b = false;
    }

    @Override // lo9
    public void b(RecyclerView recyclerView, int i, int i2) {
        n94 n94Var = this.c;
        byte b = this.a;
        n94Var.m(b);
        n94Var.o(b, i2);
        if (b == 0) {
            n94Var.n(false);
        } else if (b == 1) {
            n94Var.h(false);
        } else if (b == 2) {
            n94Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = n94Var.n;
        if (SystemClock.elapsedRealtime() - n94Var.F2 >= ViewConfiguration.getTapTimeout()) {
            n94Var.L += f;
            int M = n94Var.h.getCurrentItem() == 0 ? cn.M(38.0f) : cn.M(48.0f);
            float f2 = n94Var.L;
            if (f2 >= M) {
                n94Var.L(false);
                return;
            }
            if (f2 <= (-M)) {
                n94Var.L(true);
            } else {
                if ((frameLayout.getTag() != null || n94Var.L >= 0.0f) && (frameLayout.getTag() == null || n94Var.L <= 0.0f)) {
                    return;
                }
                n94Var.L = 0.0f;
            }
        }
    }
}
