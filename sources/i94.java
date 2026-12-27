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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class i94 extends fp9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ j94 c;

    /* JADX WARN: Multi-variable type inference failed */
    public i94(j94 j94Var, int i) {
        this.c = j94Var;
        this.a = i;
    }

    @Override // fp9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        x84 x84Var;
        int i2;
        final j94 j94Var = this.c;
        ObjectAnimator[] objectAnimatorArr = j94Var.V0;
        lp9 lp9Var = recyclerView.getLayoutManager().e;
        if (lp9Var != null && lp9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (j94Var.N0) {
                    j94Var.N0 = false;
                }
                if (b == 0) {
                    x84Var = j94Var.K0;
                } else if (b == 1) {
                    x84Var = j94Var.c0;
                } else {
                    if (b != 2) {
                        po6.j(ayb.i(b, "Unexpected argument: "));
                        return;
                    }
                    x84Var = j94Var.s0;
                }
                if (x84Var != null) {
                    x84Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (j94Var.X0 == null) {
                    d74 d74Var = new d74(j94Var, j94Var.g1, j94Var.x1.a(), j94Var.x1.f(), (byte) 0);
                    j94Var.X0 = d74Var;
                    d74Var.a();
                }
                j94Var.X0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = j94Var.U0;
            k84 k84Var = j94Var.x1;
            if ((k84Var == null || !k84Var.z()) && b != 0) {
                float O = an.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    oo9 v = j94Var.v(b);
                    int M = an.M(b == 1 ? 38.0f : 48.0f);
                    pp9 N = v.N(0);
                    if (N != null) {
                        int bottom = N.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / j94Var.f1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            j94Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = j94Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        j94Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        j94Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i64
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                j94.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (j94Var.N0) {
            j94Var.N0 = false;
        }
        this.b = false;
    }

    @Override // fp9
    public void b(RecyclerView recyclerView, int i, int i2) {
        j94 j94Var = this.c;
        byte b = this.a;
        j94Var.m(b);
        j94Var.o(b, i2);
        if (b == 0) {
            j94Var.n(false);
        } else if (b == 1) {
            j94Var.h(false);
        } else if (b == 2) {
            j94Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = j94Var.n;
        if (SystemClock.elapsedRealtime() - j94Var.F2 >= ViewConfiguration.getTapTimeout()) {
            j94Var.L += f;
            int M = j94Var.h.getCurrentItem() == 0 ? an.M(38.0f) : an.M(48.0f);
            float f2 = j94Var.L;
            if (f2 >= M) {
                j94Var.K(false);
                return;
            }
            if (f2 <= (-M)) {
                j94Var.K(true);
            } else {
                if ((frameLayout.getTag() != null || j94Var.L >= 0.0f) && (frameLayout.getTag() == null || j94Var.L <= 0.0f)) {
                    return;
                }
                j94Var.L = 0.0f;
            }
        }
    }
}
