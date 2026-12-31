// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pj3 extends hc9 {
    public boolean a;
    public final /* synthetic */ il3 b;
    public final /* synthetic */ jl3 c;

    public pj3(jl3 jl3Var, il3 il3Var) {
        this.c = jl3Var;
        this.b = il3Var;
    }

    @Override // hc9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        jl3 jl3Var = this.c;
        if (i == 1) {
            this.a = true;
            jl3Var.j3 = true;
            yq yqVar = jl3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) yqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) yqVar.c).cancel();
                yqVar.c = null;
            }
            if (jl3Var.b0.r.getText().length() == 0 && jl3Var.b0.r.hasFocus()) {
                pm.x1(jl3Var.b0.r);
                jl3Var.b0.r.clearFocus();
            }
        } else {
            jl3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            jl3Var.j2 = false;
            boolean z2 = jl3Var.g1;
            il3 il3Var = this.b;
            if (z2) {
                jl3Var.g1 = false;
                if (jl3Var.i1) {
                    fl3 fl3Var = il3Var.a;
                    int i2 = fl3.F3;
                    fl3Var.M1();
                    jl3Var.i1 = false;
                }
                il3Var.d.f();
            }
            jl3Var.Q2(il3Var);
        }
        z = ((e) jl3Var).isPaused;
        if (z) {
            return;
        }
        jl3Var.E4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ts3 ts3Var;
        fl3 fl3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        il3 il3Var = this.b;
        kj3 kj3Var = il3Var.y;
        int i3 = -i2;
        ArrayList arrayList = kj3Var.x;
        ArrayList arrayList2 = kj3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((rc9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((rc9) arrayList.get(i5)).a;
                view2.setTranslationY(view2.getTranslationY() + i3);
            }
        }
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < recyclerView.getChildCount(); i8++) {
            int U = RecyclerView.U(recyclerView.getChildAt(i8));
            if (U >= 0) {
                if (i6 == -1 || U > i6) {
                    i6 = U;
                }
                if (i7 == -1 || U < i7) {
                    i7 = U;
                }
            }
        }
        jl3 jl3Var = this.c;
        jl3Var.T2(il3Var);
        jl3Var.U = true;
        View view3 = jl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (jl3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            rc9 N = recyclerView.N(i7);
            if (!jl3Var.F3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = jl3Var.d2;
                if (i9 == i7) {
                    int i10 = jl3Var.e2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && jl3Var.f2 && (z || jl3Var.j3)) {
                            jl3Var.I3(z);
                        }
                        jl3Var.d2 = i7;
                        jl3Var.e2 = top;
                        jl3Var.f2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    jl3Var.I3(z);
                }
                jl3Var.d2 = i7;
                jl3Var.e2 = top;
                jl3Var.f2 = true;
            }
        }
        if (!jl3Var.O && recyclerView == jl3Var.i0[0].a && !jl3Var.o2) {
            aVar = ((e) jl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) jl3Var).actionBar;
                if (!aVar2.D() && !jl3Var.j2 && !jl3Var.K3.c()) {
                    if (i2 > 0 && jl3Var.F3() && jl3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    jl3Var.U = true;
                    View view4 = jl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        ek3 ek3Var = jl3Var.K3;
        if (ek3Var != null && ek3Var.c() && (fl3Var = il3Var.a) != null) {
            fl3Var.invalidate();
        }
        bk3 bk3Var = jl3Var.I0;
        if (bk3Var != null && bk3Var.getPremiumHint() != null && jl3Var.I0.getPremiumHint().c0) {
            jl3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = jl3Var.F3();
        View childAt2 = il3Var.a.getChildAt(F3 == true ? 1 : 0);
        jl3Var.e.a(i7 > F3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - jl3Var.R) + ((float) pm.M(5.0f)) < ((float) il3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (ts3Var = jl3Var.u4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        ts3Var.f(i, i2);
    }
}
