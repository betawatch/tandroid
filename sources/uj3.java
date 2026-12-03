// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uj3 extends ed9 {
    public boolean a;
    public final /* synthetic */ ql3 b;
    public final /* synthetic */ kl3 c;
    public final /* synthetic */ rl3 d;

    public uj3(rl3 rl3Var, ql3 ql3Var, kl3 kl3Var) {
        this.d = rl3Var;
        this.b = ql3Var;
        this.c = kl3Var;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        rl3 rl3Var = this.d;
        if (i == 1) {
            this.a = true;
            rl3Var.g3 = true;
            wp wpVar = rl3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) wpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) wpVar.c).cancel();
                wpVar.c = null;
            }
            if (rl3Var.Y.r.getText().length() == 0 && rl3Var.Y.r.hasFocus()) {
                ol.u1(rl3Var.Y.r);
                rl3Var.Y.r.clearFocus();
            }
        } else {
            rl3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            rl3Var.g2 = false;
            boolean z2 = rl3Var.d1;
            ql3 ql3Var = this.b;
            if (z2) {
                rl3Var.d1 = false;
                if (rl3Var.f1) {
                    nl3 nl3Var = ql3Var.a;
                    int i2 = nl3.C3;
                    nl3Var.K1();
                    rl3Var.f1 = false;
                }
                ql3Var.d.f();
            }
            rl3Var.J2(ql3Var);
        }
        z = ((e) rl3Var).isPaused;
        if (z) {
            return;
        }
        rl3Var.w4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        us3 us3Var;
        nl3 nl3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        this.c.X();
        ql3 ql3Var = this.b;
        qj3 qj3Var = ql3Var.y;
        int i3 = -i2;
        ArrayList arrayList = qj3Var.x;
        ArrayList arrayList2 = qj3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((od9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((od9) arrayList.get(i5)).a;
                view2.setTranslationY(view2.getTranslationY() + i3);
            }
        }
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < recyclerView.getChildCount(); i8++) {
            int S = RecyclerView.S(recyclerView.getChildAt(i8));
            if (S >= 0) {
                if (i6 == -1 || S > i6) {
                    i6 = S;
                }
                if (i7 == -1 || S < i7) {
                    i7 = S;
                }
            }
        }
        rl3 rl3Var = this.d;
        rl3Var.M2(ql3Var);
        rl3Var.R = true;
        View view3 = rl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (rl3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            od9 L = recyclerView.L(i7);
            if (!rl3Var.y3() || (L != null && L.b() >= 0)) {
                int top = L != null ? L.a.getTop() : 0;
                int i9 = rl3Var.a2;
                if (i9 == i7) {
                    int i10 = rl3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && rl3Var.c2 && (z || rl3Var.g3)) {
                            rl3Var.B3(z);
                        }
                        rl3Var.a2 = i7;
                        rl3Var.b2 = top;
                        rl3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    rl3Var.B3(z);
                }
                rl3Var.a2 = i7;
                rl3Var.b2 = top;
                rl3Var.c2 = true;
            }
        }
        if (!rl3Var.L && recyclerView == rl3Var.f0[0].a && !rl3Var.l2) {
            aVar = ((e) rl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) rl3Var).actionBar;
                if (!aVar2.B() && !rl3Var.g2 && !rl3Var.H3.c()) {
                    if (i2 > 0 && rl3Var.y3() && rl3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    rl3Var.R = true;
                    View view4 = rl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        jk3 jk3Var = rl3Var.H3;
        if (jk3Var != null && jk3Var.c() && (nl3Var = ql3Var.a) != null) {
            nl3Var.invalidate();
        }
        gk3 gk3Var = rl3Var.F0;
        if (gk3Var != null && gk3Var.getPremiumHint() != null && rl3Var.F0.getPremiumHint().W) {
            rl3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = rl3Var.y3();
        View childAt2 = ql3Var.a.getChildAt(y3 == true ? 1 : 0);
        rl3Var.e.a(i7 > y3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - rl3Var.O) + ((float) ol.M(5.0f)) < ((float) ql3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (us3Var = rl3Var.q4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        us3Var.f(i, i2);
    }
}
