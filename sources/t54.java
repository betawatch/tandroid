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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class t54 extends sh9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ u54 c;

    /* JADX WARN: Multi-variable type inference failed */
    public t54(u54 u54Var, int i) {
        this.c = u54Var;
        this.a = i;
    }

    @Override // sh9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        i34 i34Var;
        int i2;
        final u54 u54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = u54Var.V0;
        yh9 yh9Var = recyclerView.getLayoutManager().e;
        if (yh9Var != null && yh9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (u54Var.N0) {
                    u54Var.N0 = false;
                }
                if (b == 0) {
                    i34Var = u54Var.K0;
                } else if (b == 1) {
                    i34Var = u54Var.c0;
                } else {
                    if (b != 2) {
                        ej6.j(mob.j(b, "Unexpected argument: "));
                        return;
                    }
                    i34Var = u54Var.s0;
                }
                if (i34Var != null) {
                    i34Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (u54Var.X0 == null) {
                    t34 t34Var = new t34(u54Var, u54Var.g1, u54Var.x1.a(), u54Var.x1.d(), (byte) 0);
                    u54Var.X0 = t34Var;
                    t34Var.a();
                }
                u54Var.X0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = u54Var.U0;
            w44 w44Var = u54Var.x1;
            if ((w44Var == null || !w44Var.y()) && b != 0) {
                float O = nm.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    ch9 v = u54Var.v(b);
                    int M = nm.M(b == 1 ? 38.0f : 48.0f);
                    ci9 N = v.N(0);
                    if (N != null) {
                        int bottom = N.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / u54Var.f1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            u54Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = u54Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        u54Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        u54Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: f34
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                u54.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (u54Var.N0) {
            u54Var.N0 = false;
        }
        this.b = false;
    }

    @Override // sh9
    public void b(RecyclerView recyclerView, int i, int i2) {
        u54 u54Var = this.c;
        byte b = this.a;
        u54Var.m(b);
        u54Var.o(b, i2);
        if (b == 0) {
            u54Var.n(false);
        } else if (b == 1) {
            u54Var.h(false);
        } else if (b == 2) {
            u54Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = u54Var.n;
        if (SystemClock.elapsedRealtime() - u54Var.F2 >= ViewConfiguration.getTapTimeout()) {
            u54Var.L += f;
            int M = u54Var.h.getCurrentItem() == 0 ? nm.M(38.0f) : nm.M(48.0f);
            float f2 = u54Var.L;
            if (f2 >= M) {
                u54Var.L(false);
                return;
            }
            if (f2 <= (-M)) {
                u54Var.L(true);
            } else {
                if ((frameLayout.getTag() != null || u54Var.L >= 0.0f) && (frameLayout.getTag() == null || u54Var.L <= 0.0f)) {
                    return;
                }
                u54Var.L = 0.0f;
            }
        }
    }
}
