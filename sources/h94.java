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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class h94 extends go9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ i94 c;

    /* JADX WARN: Multi-variable type inference failed */
    public h94(i94 i94Var, int i) {
        this.c = i94Var;
        this.a = i;
    }

    @Override // go9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        w84 w84Var;
        int i2;
        final i94 i94Var = this.c;
        ObjectAnimator[] objectAnimatorArr = i94Var.V0;
        mo9 mo9Var = recyclerView.getLayoutManager().e;
        if (mo9Var != null && mo9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (i94Var.N0) {
                    i94Var.N0 = false;
                }
                if (b == 0) {
                    w84Var = i94Var.K0;
                } else if (b == 1) {
                    w84Var = i94Var.c0;
                } else {
                    if (b != 2) {
                        no6.j(uwb.i(b, "Unexpected argument: "));
                        return;
                    }
                    w84Var = i94Var.s0;
                }
                if (w84Var != null) {
                    w84Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (i94Var.X0 == null) {
                    c74 c74Var = new c74(i94Var, i94Var.g1, i94Var.x1.a(), i94Var.x1.f(), (byte) 0);
                    i94Var.X0 = c74Var;
                    c74Var.a();
                }
                i94Var.X0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = i94Var.U0;
            j84 j84Var = i94Var.x1;
            if ((j84Var == null || !j84Var.z()) && b != 0) {
                float O = an.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    pn9 v = i94Var.v(b);
                    int M = an.M(b == 1 ? 38.0f : 48.0f);
                    qo9 N = v.N(0);
                    if (N != null) {
                        int bottom = N.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / i94Var.f1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            i94Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = i94Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        i94Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        i94Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h64
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                i94.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (i94Var.N0) {
            i94Var.N0 = false;
        }
        this.b = false;
    }

    @Override // go9
    public void b(RecyclerView recyclerView, int i, int i2) {
        i94 i94Var = this.c;
        byte b = this.a;
        i94Var.m(b);
        i94Var.o(b, i2);
        if (b == 0) {
            i94Var.n(false);
        } else if (b == 1) {
            i94Var.h(false);
        } else if (b == 2) {
            i94Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = i94Var.n;
        if (SystemClock.elapsedRealtime() - i94Var.F2 >= ViewConfiguration.getTapTimeout()) {
            i94Var.L += f;
            int M = i94Var.h.getCurrentItem() == 0 ? an.M(38.0f) : an.M(48.0f);
            float f2 = i94Var.L;
            if (f2 >= M) {
                i94Var.K(false);
                return;
            }
            if (f2 <= (-M)) {
                i94Var.K(true);
            } else {
                if ((frameLayout.getTag() != null || i94Var.L >= 0.0f) && (frameLayout.getTag() == null || i94Var.L <= 0.0f)) {
                    return;
                }
                i94Var.L = 0.0f;
            }
        }
    }
}
