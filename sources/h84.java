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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class h84 extends sn9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ i84 c;

    /* JADX WARN: Multi-variable type inference failed */
    public h84(i84 i84Var, int i) {
        this.c = i84Var;
        this.a = i;
    }

    @Override // sn9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        w74 w74Var;
        int i2;
        final i84 i84Var = this.c;
        ObjectAnimator[] objectAnimatorArr = i84Var.V0;
        yn9 yn9Var = recyclerView.getLayoutManager().e;
        if (yn9Var != null && yn9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (i84Var.N0) {
                    i84Var.N0 = false;
                }
                if (b == 0) {
                    w74Var = i84Var.K0;
                } else if (b == 1) {
                    w74Var = i84Var.c0;
                } else {
                    if (b != 2) {
                        nn6.k(le9.l(b, "Unexpected argument: "));
                        return;
                    }
                    w74Var = i84Var.s0;
                }
                if (w74Var != null) {
                    w74Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (i84Var.X0 == null) {
                    c64 c64Var = new c64(i84Var, i84Var.g1, i84Var.x1.a(), i84Var.x1.f(), (byte) 0);
                    i84Var.X0 = c64Var;
                    c64Var.a();
                }
                i84Var.X0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = i84Var.U0;
            j74 j74Var = i84Var.x1;
            if ((j74Var == null || !j74Var.z()) && b != 0) {
                float O = cm.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    bn9 v = i84Var.v(b);
                    int M = cm.M(b == 1 ? 38.0f : 48.0f);
                    co9 N = v.N(0);
                    if (N != null) {
                        int bottom = N.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / i84Var.f1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            i84Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = i84Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        i84Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        i84Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h54
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                i84.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (i84Var.N0) {
            i84Var.N0 = false;
        }
        this.b = false;
    }

    @Override // sn9
    public void b(RecyclerView recyclerView, int i, int i2) {
        i84 i84Var = this.c;
        byte b = this.a;
        i84Var.m(b);
        i84Var.o(b, i2);
        if (b == 0) {
            i84Var.n(false);
        } else if (b == 1) {
            i84Var.h(false);
        } else if (b == 2) {
            i84Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = i84Var.n;
        if (SystemClock.elapsedRealtime() - i84Var.F2 >= ViewConfiguration.getTapTimeout()) {
            i84Var.L += f;
            int M = i84Var.h.getCurrentItem() == 0 ? cm.M(38.0f) : cm.M(48.0f);
            float f2 = i84Var.L;
            if (f2 >= M) {
                i84Var.K(false);
                return;
            }
            if (f2 <= (-M)) {
                i84Var.K(true);
            } else {
                if ((frameLayout.getTag() != null || i84Var.L >= 0.0f) && (frameLayout.getTag() == null || i84Var.L <= 0.0f)) {
                    return;
                }
                i84Var.L = 0.0f;
            }
        }
    }
}
