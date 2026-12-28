// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class el3 extends ag9 {
    public boolean a;
    public final /* synthetic */ ym3 b;
    public final /* synthetic */ zm3 c;

    public el3(zm3 zm3Var, ym3 ym3Var) {
        this.c = zm3Var;
        this.b = ym3Var;
    }

    @Override // ag9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        zm3 zm3Var = this.c;
        if (i == 1) {
            this.a = true;
            zm3Var.j3 = true;
            wq wqVar = zm3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) wqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) wqVar.c).cancel();
                wqVar.c = null;
            }
            if (zm3Var.b0.r.getText().length() == 0 && zm3Var.b0.r.hasFocus()) {
                nm.x1(zm3Var.b0.r);
                zm3Var.b0.r.clearFocus();
            }
        } else {
            zm3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            zm3Var.j2 = false;
            boolean z2 = zm3Var.g1;
            ym3 ym3Var = this.b;
            if (z2) {
                zm3Var.g1 = false;
                if (zm3Var.i1) {
                    vm3 vm3Var = ym3Var.a;
                    int i2 = vm3.F3;
                    vm3Var.M1();
                    zm3Var.i1 = false;
                }
                ym3Var.d.f();
            }
            zm3Var.Q2(ym3Var);
        }
        z = ((e) zm3Var).isPaused;
        if (z) {
            return;
        }
        zm3Var.E4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        iu3 iu3Var;
        vm3 vm3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        ym3 ym3Var = this.b;
        al3 al3Var = ym3Var.y;
        int i3 = -i2;
        ArrayList arrayList = al3Var.x;
        ArrayList arrayList2 = al3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((kg9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((kg9) arrayList.get(i5)).a;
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
        zm3 zm3Var = this.c;
        zm3Var.T2(ym3Var);
        zm3Var.U = true;
        View view3 = zm3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (zm3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            kg9 N = recyclerView.N(i7);
            if (!zm3Var.F3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = zm3Var.d2;
                if (i9 == i7) {
                    int i10 = zm3Var.e2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && zm3Var.f2 && (z || zm3Var.j3)) {
                            zm3Var.I3(z);
                        }
                        zm3Var.d2 = i7;
                        zm3Var.e2 = top;
                        zm3Var.f2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    zm3Var.I3(z);
                }
                zm3Var.d2 = i7;
                zm3Var.e2 = top;
                zm3Var.f2 = true;
            }
        }
        if (!zm3Var.O && recyclerView == zm3Var.i0[0].a && !zm3Var.o2) {
            aVar = ((e) zm3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) zm3Var).actionBar;
                if (!aVar2.D() && !zm3Var.j2 && !zm3Var.K3.c()) {
                    if (i2 > 0 && zm3Var.F3() && zm3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    zm3Var.U = true;
                    View view4 = zm3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        tl3 tl3Var = zm3Var.K3;
        if (tl3Var != null && tl3Var.c() && (vm3Var = ym3Var.a) != null) {
            vm3Var.invalidate();
        }
        ql3 ql3Var = zm3Var.I0;
        if (ql3Var != null && ql3Var.getPremiumHint() != null && zm3Var.I0.getPremiumHint().c0) {
            zm3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = zm3Var.F3();
        View childAt2 = ym3Var.a.getChildAt(F3 == true ? 1 : 0);
        zm3Var.e.a(i7 > F3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - zm3Var.R) + ((float) nm.M(5.0f)) < ((float) ym3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (iu3Var = zm3Var.u4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        iu3Var.f(i, i2);
    }
}
