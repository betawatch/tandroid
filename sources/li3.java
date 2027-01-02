// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class li3 extends p89 {
    public boolean a;
    public final /* synthetic */ ck3 b;
    public final /* synthetic */ dk3 c;

    public li3(dk3 dk3Var, ck3 ck3Var) {
        this.c = dk3Var;
        this.b = ck3Var;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        dk3 dk3Var = this.c;
        if (i == 1) {
            this.a = true;
            dk3Var.j3 = true;
            yq yqVar = dk3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) yqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) yqVar.c).cancel();
                yqVar.c = null;
            }
            if (dk3Var.b0.r.getText().length() == 0 && dk3Var.b0.r.hasFocus()) {
                pm.x1(dk3Var.b0.r);
                dk3Var.b0.r.clearFocus();
            }
        } else {
            dk3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            dk3Var.j2 = false;
            boolean z2 = dk3Var.g1;
            ck3 ck3Var = this.b;
            if (z2) {
                dk3Var.g1 = false;
                if (dk3Var.i1) {
                    zj3 zj3Var = ck3Var.a;
                    int i2 = zj3.F3;
                    zj3Var.M1();
                    dk3Var.i1 = false;
                }
                ck3Var.d.f();
            }
            dk3Var.Q2(ck3Var);
        }
        z = ((e) dk3Var).isPaused;
        if (z) {
            return;
        }
        dk3Var.E4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kr3 kr3Var;
        zj3 zj3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        ck3 ck3Var = this.b;
        hi3 hi3Var = ck3Var.y;
        int i3 = -i2;
        ArrayList arrayList = hi3Var.x;
        ArrayList arrayList2 = hi3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((z89) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((z89) arrayList.get(i5)).a;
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
        dk3 dk3Var = this.c;
        dk3Var.T2(ck3Var);
        dk3Var.U = true;
        View view3 = dk3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (dk3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            z89 N = recyclerView.N(i7);
            if (!dk3Var.F3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = dk3Var.d2;
                if (i9 == i7) {
                    int i10 = dk3Var.e2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && dk3Var.f2 && (z || dk3Var.j3)) {
                            dk3Var.I3(z);
                        }
                        dk3Var.d2 = i7;
                        dk3Var.e2 = top;
                        dk3Var.f2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    dk3Var.I3(z);
                }
                dk3Var.d2 = i7;
                dk3Var.e2 = top;
                dk3Var.f2 = true;
            }
        }
        if (!dk3Var.O && recyclerView == dk3Var.i0[0].a && !dk3Var.o2) {
            aVar = ((e) dk3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) dk3Var).actionBar;
                if (!aVar2.D() && !dk3Var.j2 && !dk3Var.K3.c()) {
                    if (i2 > 0 && dk3Var.F3() && dk3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    dk3Var.U = true;
                    View view4 = dk3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        aj3 aj3Var = dk3Var.K3;
        if (aj3Var != null && aj3Var.c() && (zj3Var = ck3Var.a) != null) {
            zj3Var.invalidate();
        }
        xi3 xi3Var = dk3Var.I0;
        if (xi3Var != null && xi3Var.getPremiumHint() != null && dk3Var.I0.getPremiumHint().c0) {
            dk3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = dk3Var.F3();
        View childAt2 = ck3Var.a.getChildAt(F3 == true ? 1 : 0);
        dk3Var.e.a(i7 > F3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - dk3Var.R) + ((float) pm.M(5.0f)) < ((float) ck3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (kr3Var = dk3Var.u4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        kr3Var.f(i, i2);
    }
}
