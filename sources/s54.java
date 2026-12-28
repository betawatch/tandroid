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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class s54 extends ag9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ t54 c;

    /* JADX WARN: Multi-variable type inference failed */
    public s54(t54 t54Var, int i) {
        this.c = t54Var;
        this.a = i;
    }

    @Override // ag9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        h34 h34Var;
        int i2;
        final t54 t54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = t54Var.V0;
        gg9 gg9Var = recyclerView.getLayoutManager().e;
        if (gg9Var != null && gg9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (t54Var.N0) {
                    t54Var.N0 = false;
                }
                if (b == 0) {
                    h34Var = t54Var.K0;
                } else if (b == 1) {
                    h34Var = t54Var.c0;
                } else {
                    if (b != 2) {
                        ji6.l(emb.j(b, "Unexpected argument: "));
                        return;
                    }
                    h34Var = t54Var.s0;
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
                if (t54Var.X0 == null) {
                    s34 s34Var = new s34(t54Var, t54Var.g1, t54Var.x1.a(), t54Var.x1.d(), (byte) 0);
                    t54Var.X0 = s34Var;
                    s34Var.a();
                }
                t54Var.X0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = t54Var.U0;
            v44 v44Var = t54Var.x1;
            if ((v44Var == null || !v44Var.y()) && b != 0) {
                float O = nm.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    kf9 v = t54Var.v(b);
                    int M = nm.M(b == 1 ? 38.0f : 48.0f);
                    kg9 N = v.N(0);
                    if (N != null) {
                        int bottom = N.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / t54Var.f1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            t54Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = t54Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        t54Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        t54Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e34
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                t54.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (t54Var.N0) {
            t54Var.N0 = false;
        }
        this.b = false;
    }

    @Override // ag9
    public void b(RecyclerView recyclerView, int i, int i2) {
        t54 t54Var = this.c;
        byte b = this.a;
        t54Var.m(b);
        t54Var.o(b, i2);
        if (b == 0) {
            t54Var.n(false);
        } else if (b == 1) {
            t54Var.h(false);
        } else if (b == 2) {
            t54Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = t54Var.n;
        if (SystemClock.elapsedRealtime() - t54Var.F2 >= ViewConfiguration.getTapTimeout()) {
            t54Var.L += f;
            int M = t54Var.h.getCurrentItem() == 0 ? nm.M(38.0f) : nm.M(48.0f);
            float f2 = t54Var.L;
            if (f2 >= M) {
                t54Var.L(false);
                return;
            }
            if (f2 <= (-M)) {
                t54Var.L(true);
            } else {
                if ((frameLayout.getTag() != null || t54Var.L >= 0.0f) && (frameLayout.getTag() == null || t54Var.L <= 0.0f)) {
                    return;
                }
                t54Var.L = 0.0f;
            }
        }
    }
}
