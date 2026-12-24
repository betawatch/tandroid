// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jo3 extends lp9 {
    public boolean a;
    public final /* synthetic */ fq3 b;
    public final /* synthetic */ gq3 c;

    public jo3(gq3 gq3Var, fq3 fq3Var) {
        this.c = gq3Var;
        this.b = fq3Var;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        gq3 gq3Var = this.c;
        if (i == 1) {
            this.a = true;
            gq3Var.j3 = true;
            lr lrVar = gq3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) lrVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) lrVar.c).cancel();
                lrVar.c = null;
            }
            if (gq3Var.b0.r.getText().length() == 0 && gq3Var.b0.r.hasFocus()) {
                cn.x1(gq3Var.b0.r);
                gq3Var.b0.r.clearFocus();
            }
        } else {
            gq3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            gq3Var.j2 = false;
            boolean z2 = gq3Var.g1;
            fq3 fq3Var = this.b;
            if (z2) {
                gq3Var.g1 = false;
                if (gq3Var.i1) {
                    cq3 cq3Var = fq3Var.a;
                    int i2 = cq3.F3;
                    cq3Var.L1();
                    gq3Var.i1 = false;
                }
                fq3Var.d.f();
            }
            gq3Var.Q2(fq3Var);
        }
        z = ((e) gq3Var).isPaused;
        if (z) {
            return;
        }
        gq3Var.E4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qx3 qx3Var;
        cq3 cq3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        fq3 fq3Var = this.b;
        fo3 fo3Var = fq3Var.y;
        int i3 = -i2;
        ArrayList arrayList = fo3Var.x;
        ArrayList arrayList2 = fo3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((vp9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((vp9) arrayList.get(i5)).a;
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
        gq3 gq3Var = this.c;
        gq3Var.T2(fq3Var);
        gq3Var.U = true;
        View view3 = gq3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (gq3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            vp9 N = recyclerView.N(i7);
            if (!gq3Var.F3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = gq3Var.d2;
                if (i9 == i7) {
                    int i10 = gq3Var.e2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && gq3Var.f2 && (z || gq3Var.j3)) {
                            gq3Var.I3(z);
                        }
                        gq3Var.d2 = i7;
                        gq3Var.e2 = top;
                        gq3Var.f2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    gq3Var.I3(z);
                }
                gq3Var.d2 = i7;
                gq3Var.e2 = top;
                gq3Var.f2 = true;
            }
        }
        if (!gq3Var.O && recyclerView == gq3Var.i0[0].a && !gq3Var.o2) {
            aVar = ((e) gq3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) gq3Var).actionBar;
                if (!aVar2.D() && !gq3Var.j2 && !gq3Var.K3.c()) {
                    if (i2 > 0 && gq3Var.F3() && gq3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    gq3Var.U = true;
                    View view4 = gq3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        yo3 yo3Var = gq3Var.K3;
        if (yo3Var != null && yo3Var.c() && (cq3Var = fq3Var.a) != null) {
            cq3Var.invalidate();
        }
        vo3 vo3Var = gq3Var.I0;
        if (vo3Var != null && vo3Var.getPremiumHint() != null && gq3Var.I0.getPremiumHint().c0) {
            gq3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = gq3Var.F3();
        View childAt2 = fq3Var.a.getChildAt(F3 == true ? 1 : 0);
        gq3Var.e.a(i7 > F3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - gq3Var.R) + ((float) cn.M(5.0f)) < ((float) fq3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (qx3Var = gq3Var.u4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        qx3Var.f(i, i2);
    }
}
