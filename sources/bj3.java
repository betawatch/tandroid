// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bj3 extends pc9 {
    public boolean a;
    public final /* synthetic */ xk3 b;
    public final /* synthetic */ rk3 c;
    public final /* synthetic */ yk3 d;

    public bj3(yk3 yk3Var, xk3 xk3Var, rk3 rk3Var) {
        this.d = yk3Var;
        this.b = xk3Var;
        this.c = rk3Var;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        yk3 yk3Var = this.d;
        if (i == 1) {
            this.a = true;
            yk3Var.g3 = true;
            jp jpVar = yk3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) jpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) jpVar.c).cancel();
                jpVar.c = null;
            }
            if (yk3Var.Y.r.getText().length() == 0 && yk3Var.Y.r.hasFocus()) {
                gl.u1(yk3Var.Y.r);
                yk3Var.Y.r.clearFocus();
            }
        } else {
            yk3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            yk3Var.g2 = false;
            boolean z2 = yk3Var.d1;
            xk3 xk3Var = this.b;
            if (z2) {
                yk3Var.d1 = false;
                if (yk3Var.f1) {
                    uk3 uk3Var = xk3Var.a;
                    int i2 = uk3.C3;
                    uk3Var.J1();
                    yk3Var.f1 = false;
                }
                xk3Var.d.f();
            }
            yk3Var.J2(xk3Var);
        }
        z = ((e) yk3Var).isPaused;
        if (z) {
            return;
        }
        yk3Var.w4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        as3 as3Var;
        uk3 uk3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        this.c.V();
        xk3 xk3Var = this.b;
        xi3 xi3Var = xk3Var.y;
        int i3 = -i2;
        ArrayList arrayList = xi3Var.x;
        ArrayList arrayList2 = xi3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((zc9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((zc9) arrayList.get(i5)).a;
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
        yk3 yk3Var = this.d;
        yk3Var.M2(xk3Var);
        yk3Var.R = true;
        View view3 = yk3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (yk3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            zc9 L = recyclerView.L(i7);
            if (!yk3Var.y3() || (L != null && L.b() >= 0)) {
                int top = L != null ? L.a.getTop() : 0;
                int i9 = yk3Var.a2;
                if (i9 == i7) {
                    int i10 = yk3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && yk3Var.c2 && (z || yk3Var.g3)) {
                            yk3Var.B3(z);
                        }
                        yk3Var.a2 = i7;
                        yk3Var.b2 = top;
                        yk3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    yk3Var.B3(z);
                }
                yk3Var.a2 = i7;
                yk3Var.b2 = top;
                yk3Var.c2 = true;
            }
        }
        if (!yk3Var.L && recyclerView == yk3Var.f0[0].a && !yk3Var.l2) {
            aVar = ((e) yk3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) yk3Var).actionBar;
                if (!aVar2.C() && !yk3Var.g2 && !yk3Var.H3.c()) {
                    if (i2 > 0 && yk3Var.y3() && yk3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    yk3Var.R = true;
                    View view4 = yk3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        qj3 qj3Var = yk3Var.H3;
        if (qj3Var != null && qj3Var.c() && (uk3Var = xk3Var.a) != null) {
            uk3Var.invalidate();
        }
        nj3 nj3Var = yk3Var.F0;
        if (nj3Var != null && nj3Var.getPremiumHint() != null && yk3Var.F0.getPremiumHint().W) {
            yk3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = yk3Var.y3();
        View childAt2 = xk3Var.a.getChildAt(y3 == true ? 1 : 0);
        yk3Var.e.a(i7 > y3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - yk3Var.O) + ((float) gl.M(5.0f)) < ((float) xk3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (as3Var = yk3Var.q4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        as3Var.f(i, i2);
    }
}
