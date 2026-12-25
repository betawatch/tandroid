// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ho3 extends lo9 {
    public boolean a;
    public final /* synthetic */ dq3 b;
    public final /* synthetic */ eq3 c;

    public ho3(eq3 eq3Var, dq3 dq3Var) {
        this.c = eq3Var;
        this.b = dq3Var;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        eq3 eq3Var = this.c;
        if (i == 1) {
            this.a = true;
            eq3Var.j3 = true;
            lr lrVar = eq3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) lrVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) lrVar.c).cancel();
                lrVar.c = null;
            }
            if (eq3Var.b0.r.getText().length() == 0 && eq3Var.b0.r.hasFocus()) {
                cn.x1(eq3Var.b0.r);
                eq3Var.b0.r.clearFocus();
            }
        } else {
            eq3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            eq3Var.j2 = false;
            boolean z2 = eq3Var.g1;
            dq3 dq3Var = this.b;
            if (z2) {
                eq3Var.g1 = false;
                if (eq3Var.i1) {
                    aq3 aq3Var = dq3Var.a;
                    int i2 = aq3.F3;
                    aq3Var.M1();
                    eq3Var.i1 = false;
                }
                dq3Var.d.f();
            }
            eq3Var.Q2(dq3Var);
        }
        z = ((e) eq3Var).isPaused;
        if (z) {
            return;
        }
        eq3Var.E4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ox3 ox3Var;
        aq3 aq3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        dq3 dq3Var = this.b;
        do3 do3Var = dq3Var.y;
        int i3 = -i2;
        ArrayList arrayList = do3Var.x;
        ArrayList arrayList2 = do3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((vo9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((vo9) arrayList.get(i5)).a;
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
        eq3 eq3Var = this.c;
        eq3Var.T2(dq3Var);
        eq3Var.U = true;
        View view3 = eq3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (eq3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            vo9 N = recyclerView.N(i7);
            if (!eq3Var.F3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = eq3Var.d2;
                if (i9 == i7) {
                    int i10 = eq3Var.e2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && eq3Var.f2 && (z || eq3Var.j3)) {
                            eq3Var.I3(z);
                        }
                        eq3Var.d2 = i7;
                        eq3Var.e2 = top;
                        eq3Var.f2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    eq3Var.I3(z);
                }
                eq3Var.d2 = i7;
                eq3Var.e2 = top;
                eq3Var.f2 = true;
            }
        }
        if (!eq3Var.O && recyclerView == eq3Var.i0[0].a && !eq3Var.o2) {
            aVar = ((e) eq3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) eq3Var).actionBar;
                if (!aVar2.E() && !eq3Var.j2 && !eq3Var.K3.c()) {
                    if (i2 > 0 && eq3Var.F3() && eq3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    eq3Var.U = true;
                    View view4 = eq3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        wo3 wo3Var = eq3Var.K3;
        if (wo3Var != null && wo3Var.c() && (aq3Var = dq3Var.a) != null) {
            aq3Var.invalidate();
        }
        to3 to3Var = eq3Var.I0;
        if (to3Var != null && to3Var.getPremiumHint() != null && eq3Var.I0.getPremiumHint().c0) {
            eq3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = eq3Var.F3();
        View childAt2 = dq3Var.a.getChildAt(F3 == true ? 1 : 0);
        eq3Var.e.a(i7 > F3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - eq3Var.R) + ((float) cn.M(5.0f)) < ((float) dq3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (ox3Var = eq3Var.u4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        ox3Var.f(i, i2);
    }
}
