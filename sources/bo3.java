// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bo3 extends go9 {
    public boolean a;
    public final /* synthetic */ xp3 b;
    public final /* synthetic */ yp3 c;

    public bo3(yp3 yp3Var, xp3 xp3Var) {
        this.c = yp3Var;
        this.b = xp3Var;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        yp3 yp3Var = this.c;
        if (i == 1) {
            this.a = true;
            yp3Var.j3 = true;
            jr jrVar = yp3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) jrVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) jrVar.c).cancel();
                jrVar.c = null;
            }
            if (yp3Var.b0.r.getText().length() == 0 && yp3Var.b0.r.hasFocus()) {
                an.x1(yp3Var.b0.r);
                yp3Var.b0.r.clearFocus();
            }
        } else {
            yp3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            yp3Var.j2 = false;
            boolean z2 = yp3Var.g1;
            xp3 xp3Var = this.b;
            if (z2) {
                yp3Var.g1 = false;
                if (yp3Var.i1) {
                    up3 up3Var = xp3Var.a;
                    int i2 = up3.F3;
                    up3Var.M1();
                    yp3Var.i1 = false;
                }
                xp3Var.d.f();
            }
            yp3Var.Q2(xp3Var);
        }
        z = ((e) yp3Var).isPaused;
        if (z) {
            return;
        }
        yp3Var.E4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jx3 jx3Var;
        up3 up3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        xp3 xp3Var = this.b;
        xn3 xn3Var = xp3Var.y;
        int i3 = -i2;
        ArrayList arrayList = xn3Var.x;
        ArrayList arrayList2 = xn3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((qo9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((qo9) arrayList.get(i5)).a;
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
        yp3 yp3Var = this.c;
        yp3Var.T2(xp3Var);
        yp3Var.U = true;
        View view3 = yp3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (yp3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            qo9 N = recyclerView.N(i7);
            if (!yp3Var.F3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = yp3Var.d2;
                if (i9 == i7) {
                    int i10 = yp3Var.e2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && yp3Var.f2 && (z || yp3Var.j3)) {
                            yp3Var.I3(z);
                        }
                        yp3Var.d2 = i7;
                        yp3Var.e2 = top;
                        yp3Var.f2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    yp3Var.I3(z);
                }
                yp3Var.d2 = i7;
                yp3Var.e2 = top;
                yp3Var.f2 = true;
            }
        }
        if (!yp3Var.O && recyclerView == yp3Var.i0[0].a && !yp3Var.o2) {
            aVar = ((e) yp3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) yp3Var).actionBar;
                if (!aVar2.D() && !yp3Var.j2 && !yp3Var.K3.c()) {
                    if (i2 > 0 && yp3Var.F3() && yp3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    yp3Var.U = true;
                    View view4 = yp3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        qo3 qo3Var = yp3Var.K3;
        if (qo3Var != null && qo3Var.c() && (up3Var = xp3Var.a) != null) {
            up3Var.invalidate();
        }
        no3 no3Var = yp3Var.I0;
        if (no3Var != null && no3Var.getPremiumHint() != null && yp3Var.I0.getPremiumHint().c0) {
            yp3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = yp3Var.F3();
        View childAt2 = xp3Var.a.getChildAt(F3 == true ? 1 : 0);
        yp3Var.e.a(i7 > F3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - yp3Var.R) + ((float) an.M(5.0f)) < ((float) xp3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (jx3Var = yp3Var.u4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        jx3Var.f(i, i2);
    }
}
