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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class c24 extends p89 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ d24 c;

    /* JADX WARN: Multi-variable type inference failed */
    public c24(d24 d24Var, int i) {
        this.c = d24Var;
        this.a = i;
    }

    @Override // p89
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        yz3 yz3Var;
        int i2;
        final d24 d24Var = this.c;
        ObjectAnimator[] objectAnimatorArr = d24Var.V0;
        v89 v89Var = recyclerView.getLayoutManager().e;
        if (v89Var != null && v89Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (d24Var.N0) {
                    d24Var.N0 = false;
                }
                if (b == 0) {
                    yz3Var = d24Var.K0;
                } else if (b == 1) {
                    yz3Var = d24Var.c0;
                } else {
                    if (b != 2) {
                        ld6.l(dja.j(b, "Unexpected argument: "));
                        return;
                    }
                    yz3Var = d24Var.s0;
                }
                if (yz3Var != null) {
                    yz3Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (d24Var.X0 == null) {
                    j04 j04Var = new j04(d24Var, d24Var.g1, d24Var.x1.a(), d24Var.x1.G(), (byte) 0);
                    d24Var.X0 = j04Var;
                    j04Var.a();
                }
                d24Var.X0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = d24Var.U0;
            i14 i14Var = d24Var.x1;
            if ((i14Var == null || !i14Var.J2()) && b != 0) {
                float O = pm.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    a89 v = d24Var.v(b);
                    int M = pm.M(b == 1 ? 38.0f : 48.0f);
                    z89 N = v.N(0);
                    if (N != null) {
                        int bottom = N.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / d24Var.f1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            d24Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = d24Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        d24Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        d24Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vz3
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                d24.this.U0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (d24Var.N0) {
            d24Var.N0 = false;
        }
        this.b = false;
    }

    @Override // p89
    public void b(RecyclerView recyclerView, int i, int i2) {
        d24 d24Var = this.c;
        byte b = this.a;
        d24Var.m(b);
        d24Var.o(b, i2);
        if (b == 0) {
            d24Var.n(false);
        } else if (b == 1) {
            d24Var.h(false);
        } else if (b == 2) {
            d24Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = d24Var.n;
        if (SystemClock.elapsedRealtime() - d24Var.F2 >= ViewConfiguration.getTapTimeout()) {
            d24Var.L += f;
            int M = d24Var.h.getCurrentItem() == 0 ? pm.M(38.0f) : pm.M(48.0f);
            float f2 = d24Var.L;
            if (f2 >= M) {
                d24Var.L(false);
                return;
            }
            if (f2 <= (-M)) {
                d24Var.L(true);
            } else {
                if ((frameLayout.getTag() != null || d24Var.L >= 0.0f) && (frameLayout.getTag() == null || d24Var.L <= 0.0f)) {
                    return;
                }
                d24Var.L = 0.0f;
            }
        }
    }
}
