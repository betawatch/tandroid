// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qk3 extends rg9 {
    public boolean a;
    public final /* synthetic */ mm3 b;
    public final /* synthetic */ nm3 c;

    public qk3(nm3 nm3Var, mm3 mm3Var) {
        this.c = nm3Var;
        this.b = mm3Var;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        nm3 nm3Var = this.c;
        if (i == 1) {
            this.a = true;
            nm3Var.g3 = true;
            kq kqVar = nm3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kqVar.c).cancel();
                kqVar.c = null;
            }
            if (nm3Var.Y.r.getText().length() == 0 && nm3Var.Y.r.hasFocus()) {
                bm.w1(nm3Var.Y.r);
                nm3Var.Y.r.clearFocus();
            }
        } else {
            nm3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            nm3Var.g2 = false;
            boolean z2 = nm3Var.d1;
            mm3 mm3Var = this.b;
            if (z2) {
                nm3Var.d1 = false;
                if (nm3Var.f1) {
                    jm3 jm3Var = mm3Var.a;
                    int i2 = jm3.D3;
                    jm3Var.K1();
                    nm3Var.f1 = false;
                }
                mm3Var.d.f();
            }
            nm3Var.J2(mm3Var);
        }
        z = ((e) nm3Var).isPaused;
        if (z) {
            return;
        }
        nm3Var.x4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qt3 qt3Var;
        jm3 jm3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        mm3 mm3Var = this.b;
        mk3 mk3Var = mm3Var.y;
        int i3 = -i2;
        ArrayList arrayList = mk3Var.x;
        ArrayList arrayList2 = mk3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((bh9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((bh9) arrayList.get(i5)).a;
                view2.setTranslationY(view2.getTranslationY() + i3);
            }
        }
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < recyclerView.getChildCount(); i8++) {
            int T = RecyclerView.T(recyclerView.getChildAt(i8));
            if (T >= 0) {
                if (i6 == -1 || T > i6) {
                    i6 = T;
                }
                if (i7 == -1 || T < i7) {
                    i7 = T;
                }
            }
        }
        nm3 nm3Var = this.c;
        nm3Var.M2(mm3Var);
        nm3Var.R = true;
        View view3 = nm3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (nm3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            bh9 M = recyclerView.M(i7);
            if (!nm3Var.y3() || (M != null && M.b() >= 0)) {
                int top = M != null ? M.a.getTop() : 0;
                int i9 = nm3Var.a2;
                if (i9 == i7) {
                    int i10 = nm3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && nm3Var.c2 && (z || nm3Var.g3)) {
                            nm3Var.B3(z);
                        }
                        nm3Var.a2 = i7;
                        nm3Var.b2 = top;
                        nm3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    nm3Var.B3(z);
                }
                nm3Var.a2 = i7;
                nm3Var.b2 = top;
                nm3Var.c2 = true;
            }
        }
        if (!nm3Var.L && recyclerView == nm3Var.f0[0].a && !nm3Var.l2) {
            aVar = ((e) nm3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) nm3Var).actionBar;
                if (!aVar2.C() && !nm3Var.g2 && !nm3Var.H3.c()) {
                    if (i2 > 0 && nm3Var.y3() && nm3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.V(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    nm3Var.R = true;
                    View view4 = nm3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        fl3 fl3Var = nm3Var.H3;
        if (fl3Var != null && fl3Var.c() && (jm3Var = mm3Var.a) != null) {
            jm3Var.invalidate();
        }
        cl3 cl3Var = nm3Var.F0;
        if (cl3Var != null && cl3Var.getPremiumHint() != null && nm3Var.F0.getPremiumHint().W) {
            nm3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = nm3Var.y3();
        View childAt2 = mm3Var.a.getChildAt(y3 == true ? 1 : 0);
        nm3Var.e.a(i7 > y3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - nm3Var.O) + ((float) bm.M(5.0f)) < ((float) mm3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (qt3Var = nm3Var.r4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        qt3Var.f(i, i2);
    }
}
