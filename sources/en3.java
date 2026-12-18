// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class en3 extends sn9 {
    public boolean a;
    public final /* synthetic */ ap3 b;
    public final /* synthetic */ bp3 c;

    public en3(bp3 bp3Var, ap3 ap3Var) {
        this.c = bp3Var;
        this.b = ap3Var;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        bp3 bp3Var = this.c;
        if (i == 1) {
            this.a = true;
            bp3Var.j3 = true;
            lq lqVar = bp3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) lqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) lqVar.c).cancel();
                lqVar.c = null;
            }
            if (bp3Var.b0.r.getText().length() == 0 && bp3Var.b0.r.hasFocus()) {
                cm.w1(bp3Var.b0.r);
                bp3Var.b0.r.clearFocus();
            }
        } else {
            bp3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            bp3Var.j2 = false;
            boolean z2 = bp3Var.g1;
            ap3 ap3Var = this.b;
            if (z2) {
                bp3Var.g1 = false;
                if (bp3Var.i1) {
                    xo3 xo3Var = ap3Var.a;
                    int i2 = xo3.G3;
                    xo3Var.K1();
                    bp3Var.i1 = false;
                }
                ap3Var.d.f();
            }
            bp3Var.Q2(ap3Var);
        }
        z = ((e) bp3Var).isPaused;
        if (z) {
            return;
        }
        bp3Var.E4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jw3 jw3Var;
        xo3 xo3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        ap3 ap3Var = this.b;
        an3 an3Var = ap3Var.y;
        int i3 = -i2;
        ArrayList arrayList = an3Var.x;
        ArrayList arrayList2 = an3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((co9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((co9) arrayList.get(i5)).a;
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
        bp3 bp3Var = this.c;
        bp3Var.T2(ap3Var);
        bp3Var.U = true;
        View view3 = bp3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (bp3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            co9 N = recyclerView.N(i7);
            if (!bp3Var.F3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = bp3Var.d2;
                if (i9 == i7) {
                    int i10 = bp3Var.e2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && bp3Var.f2 && (z || bp3Var.j3)) {
                            bp3Var.I3(z);
                        }
                        bp3Var.d2 = i7;
                        bp3Var.e2 = top;
                        bp3Var.f2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    bp3Var.I3(z);
                }
                bp3Var.d2 = i7;
                bp3Var.e2 = top;
                bp3Var.f2 = true;
            }
        }
        if (!bp3Var.O && recyclerView == bp3Var.i0[0].a && !bp3Var.o2) {
            aVar = ((e) bp3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) bp3Var).actionBar;
                if (!aVar2.B() && !bp3Var.j2 && !bp3Var.K3.c()) {
                    if (i2 > 0 && bp3Var.F3() && bp3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    bp3Var.U = true;
                    View view4 = bp3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        tn3 tn3Var = bp3Var.K3;
        if (tn3Var != null && tn3Var.c() && (xo3Var = ap3Var.a) != null) {
            xo3Var.invalidate();
        }
        qn3 qn3Var = bp3Var.I0;
        if (qn3Var != null && qn3Var.getPremiumHint() != null && bp3Var.I0.getPremiumHint().c0) {
            bp3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = bp3Var.F3();
        View childAt2 = ap3Var.a.getChildAt(F3 == true ? 1 : 0);
        bp3Var.e.a(i7 > F3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - bp3Var.R) + ((float) cm.M(5.0f)) < ((float) ap3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (jw3Var = bp3Var.u4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        jw3Var.f(i, i2);
    }
}
