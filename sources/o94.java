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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class o94 extends lp9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ p94 c;

    /* JADX WARN: Multi-variable type inference failed */
    public o94(p94 p94Var, int i) {
        this.c = p94Var;
        this.a = i;
    }

    @Override // lp9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        d94 d94Var;
        int i2;
        final p94 p94Var = this.c;
        ObjectAnimator[] objectAnimatorArr = p94Var.V0;
        rp9 rp9Var = recyclerView.getLayoutManager().e;
        if (rp9Var != null && rp9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (p94Var.N0) {
                    p94Var.N0 = false;
                }
                if (b == 0) {
                    d94Var = p94Var.K0;
                } else if (b == 1) {
                    d94Var = p94Var.c0;
                } else {
                    if (b != 2) {
                        wo6.j(dg9.m(b, "Unexpected argument: "));
                        return;
                    }
                    d94Var = p94Var.s0;
                }
                if (d94Var != null) {
                    d94Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (p94Var.X0 == null) {
                    j74 j74Var = new j74(p94Var, p94Var.g1, p94Var.x1.a(), p94Var.x1.f(), (byte) 0);
                    p94Var.X0 = j74Var;
                    j74Var.a();
                }
                p94Var.X0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = p94Var.U0;
            q84 q84Var = p94Var.x1;
            if ((q84Var == null || !q84Var.z()) && b != 0) {
                float O = cn.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    uo9 v = p94Var.v(b);
                    int M = cn.M(b == 1 ? 38.0f : 48.0f);
                    vp9 N = v.N(0);
                    if (N != null) {
                        int bottom = N.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / p94Var.f1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            p94Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = p94Var.x(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        p94Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        p94Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o64
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                p94.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (p94Var.N0) {
            p94Var.N0 = false;
        }
        this.b = false;
    }

    @Override // lp9
    public void b(RecyclerView recyclerView, int i, int i2) {
        p94 p94Var = this.c;
        byte b = this.a;
        p94Var.m(b);
        p94Var.o(b, i2);
        if (b == 0) {
            p94Var.n(false);
        } else if (b == 1) {
            p94Var.h(false);
        } else if (b == 2) {
            p94Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = p94Var.n;
        if (SystemClock.elapsedRealtime() - p94Var.F2 >= ViewConfiguration.getTapTimeout()) {
            p94Var.L += f;
            int M = p94Var.h.getCurrentItem() == 0 ? cn.M(38.0f) : cn.M(48.0f);
            float f2 = p94Var.L;
            if (f2 >= M) {
                p94Var.L(false);
                return;
            }
            if (f2 <= (-M)) {
                p94Var.L(true);
            } else {
                if ((frameLayout.getTag() != null || p94Var.L >= 0.0f) && (frameLayout.getTag() == null || p94Var.L <= 0.0f)) {
                    return;
                }
                p94Var.L = 0.0f;
            }
        }
    }
}
