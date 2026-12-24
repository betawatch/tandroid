// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qk3 extends si9 {
    public boolean a;
    public final /* synthetic */ nm3 b;
    public final /* synthetic */ om3 c;

    public qk3(om3 om3Var, nm3 nm3Var) {
        this.c = om3Var;
        this.b = nm3Var;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        om3 om3Var = this.c;
        if (i == 1) {
            this.a = true;
            om3Var.g3 = true;
            kq kqVar = om3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kqVar.c).cancel();
                kqVar.c = null;
            }
            if (om3Var.Y.r.getText().length() == 0 && om3Var.Y.r.hasFocus()) {
                bm.x1(om3Var.Y.r);
                om3Var.Y.r.clearFocus();
            }
        } else {
            om3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            om3Var.g2 = false;
            boolean z2 = om3Var.d1;
            nm3 nm3Var = this.b;
            if (z2) {
                om3Var.d1 = false;
                if (om3Var.f1) {
                    km3 km3Var = nm3Var.a;
                    int i2 = km3.C3;
                    km3Var.L1();
                    om3Var.f1 = false;
                }
                nm3Var.d.f();
            }
            om3Var.J2(nm3Var);
        }
        z = ((e) om3Var).isPaused;
        if (z) {
            return;
        }
        om3Var.x4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wt3 wt3Var;
        km3 km3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        nm3 nm3Var = this.b;
        mk3 mk3Var = nm3Var.y;
        int i3 = -i2;
        ArrayList arrayList = mk3Var.x;
        ArrayList arrayList2 = mk3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((cj9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((cj9) arrayList.get(i5)).a;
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
        om3 om3Var = this.c;
        om3Var.M2(nm3Var);
        om3Var.R = true;
        View view3 = om3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (om3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            cj9 N = recyclerView.N(i7);
            if (!om3Var.y3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = om3Var.a2;
                if (i9 == i7) {
                    int i10 = om3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && om3Var.c2 && (z || om3Var.g3)) {
                            om3Var.B3(z);
                        }
                        om3Var.a2 = i7;
                        om3Var.b2 = top;
                        om3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    om3Var.B3(z);
                }
                om3Var.a2 = i7;
                om3Var.b2 = top;
                om3Var.c2 = true;
            }
        }
        if (!om3Var.L && recyclerView == om3Var.f0[0].a && !om3Var.l2) {
            aVar = ((e) om3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) om3Var).actionBar;
                if (!aVar2.C() && !om3Var.g2 && !om3Var.H3.c()) {
                    if (i2 > 0 && om3Var.y3() && om3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    om3Var.R = true;
                    View view4 = om3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        fl3 fl3Var = om3Var.H3;
        if (fl3Var != null && fl3Var.c() && (km3Var = nm3Var.a) != null) {
            km3Var.invalidate();
        }
        cl3 cl3Var = om3Var.F0;
        if (cl3Var != null && cl3Var.getPremiumHint() != null && om3Var.F0.getPremiumHint().W) {
            om3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = om3Var.y3();
        View childAt2 = nm3Var.a.getChildAt(y3 == true ? 1 : 0);
        om3Var.e.a(i7 > y3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - om3Var.O) + ((float) bm.M(5.0f)) < ((float) nm3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (wt3Var = om3Var.r4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        wt3Var.f(i, i2);
    }
}
