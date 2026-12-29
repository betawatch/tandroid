// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fl3 extends sh9 {
    public boolean a;
    public final /* synthetic */ zm3 b;
    public final /* synthetic */ an3 c;

    public fl3(an3 an3Var, zm3 zm3Var) {
        this.c = an3Var;
        this.b = zm3Var;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        an3 an3Var = this.c;
        if (i == 1) {
            this.a = true;
            an3Var.j3 = true;
            wq wqVar = an3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) wqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) wqVar.c).cancel();
                wqVar.c = null;
            }
            if (an3Var.b0.r.getText().length() == 0 && an3Var.b0.r.hasFocus()) {
                nm.x1(an3Var.b0.r);
                an3Var.b0.r.clearFocus();
            }
        } else {
            an3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            an3Var.j2 = false;
            boolean z2 = an3Var.g1;
            zm3 zm3Var = this.b;
            if (z2) {
                an3Var.g1 = false;
                if (an3Var.i1) {
                    wm3 wm3Var = zm3Var.a;
                    int i2 = wm3.F3;
                    wm3Var.M1();
                    an3Var.i1 = false;
                }
                zm3Var.d.f();
            }
            an3Var.Q2(zm3Var);
        }
        z = ((e) an3Var).isPaused;
        if (z) {
            return;
        }
        an3Var.E4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ju3 ju3Var;
        wm3 wm3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        zm3 zm3Var = this.b;
        bl3 bl3Var = zm3Var.y;
        int i3 = -i2;
        ArrayList arrayList = bl3Var.x;
        ArrayList arrayList2 = bl3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((ci9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((ci9) arrayList.get(i5)).a;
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
        an3 an3Var = this.c;
        an3Var.T2(zm3Var);
        an3Var.U = true;
        View view3 = an3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (an3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            ci9 N = recyclerView.N(i7);
            if (!an3Var.F3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = an3Var.d2;
                if (i9 == i7) {
                    int i10 = an3Var.e2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && an3Var.f2 && (z || an3Var.j3)) {
                            an3Var.I3(z);
                        }
                        an3Var.d2 = i7;
                        an3Var.e2 = top;
                        an3Var.f2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    an3Var.I3(z);
                }
                an3Var.d2 = i7;
                an3Var.e2 = top;
                an3Var.f2 = true;
            }
        }
        if (!an3Var.O && recyclerView == an3Var.i0[0].a && !an3Var.o2) {
            aVar = ((e) an3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) an3Var).actionBar;
                if (!aVar2.D() && !an3Var.j2 && !an3Var.K3.c()) {
                    if (i2 > 0 && an3Var.F3() && an3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    an3Var.U = true;
                    View view4 = an3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        ul3 ul3Var = an3Var.K3;
        if (ul3Var != null && ul3Var.c() && (wm3Var = zm3Var.a) != null) {
            wm3Var.invalidate();
        }
        rl3 rl3Var = an3Var.I0;
        if (rl3Var != null && rl3Var.getPremiumHint() != null && an3Var.I0.getPremiumHint().c0) {
            an3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = an3Var.F3();
        View childAt2 = zm3Var.a.getChildAt(F3 == true ? 1 : 0);
        an3Var.e.a(i7 > F3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - an3Var.R) + ((float) nm.M(5.0f)) < ((float) zm3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (ju3Var = an3Var.u4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        ju3Var.f(i, i2);
    }
}
