// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class co3 extends fp9 {
    public boolean a;
    public final /* synthetic */ yp3 b;
    public final /* synthetic */ zp3 c;

    public co3(zp3 zp3Var, yp3 yp3Var) {
        this.c = zp3Var;
        this.b = yp3Var;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        zp3 zp3Var = this.c;
        if (i == 1) {
            this.a = true;
            zp3Var.j3 = true;
            jr jrVar = zp3Var.i0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) jrVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) jrVar.c).cancel();
                jrVar.c = null;
            }
            if (zp3Var.b0.r.getText().length() == 0 && zp3Var.b0.r.hasFocus()) {
                an.x1(zp3Var.b0.r);
                zp3Var.b0.r.clearFocus();
            }
        } else {
            zp3Var.j3 = false;
        }
        if (i == 0) {
            this.a = false;
            zp3Var.j2 = false;
            boolean z2 = zp3Var.g1;
            yp3 yp3Var = this.b;
            if (z2) {
                zp3Var.g1 = false;
                if (zp3Var.i1) {
                    vp3 vp3Var = yp3Var.a;
                    int i2 = vp3.F3;
                    vp3Var.M1();
                    zp3Var.i1 = false;
                }
                yp3Var.d.f();
            }
            zp3Var.Q2(yp3Var);
        }
        z = ((e) zp3Var).isPaused;
        if (z) {
            return;
        }
        zp3Var.E4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kx3 kx3Var;
        vp3 vp3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        yp3 yp3Var = this.b;
        yn3 yn3Var = yp3Var.y;
        int i3 = -i2;
        ArrayList arrayList = yn3Var.x;
        ArrayList arrayList2 = yn3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((pp9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((pp9) arrayList.get(i5)).a;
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
        zp3 zp3Var = this.c;
        zp3Var.T2(yp3Var);
        zp3Var.U = true;
        View view3 = zp3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (zp3Var.W0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            pp9 N = recyclerView.N(i7);
            if (!zp3Var.F3() || (N != null && N.b() >= 0)) {
                int top = N != null ? N.a.getTop() : 0;
                int i9 = zp3Var.d2;
                if (i9 == i7) {
                    int i10 = zp3Var.e2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && zp3Var.f2 && (z || zp3Var.j3)) {
                            zp3Var.I3(z);
                        }
                        zp3Var.d2 = i7;
                        zp3Var.e2 = top;
                        zp3Var.f2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    zp3Var.I3(z);
                }
                zp3Var.d2 = i7;
                zp3Var.e2 = top;
                zp3Var.f2 = true;
            }
        }
        if (!zp3Var.O && recyclerView == zp3Var.i0[0].a && !zp3Var.o2) {
            aVar = ((e) zp3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) zp3Var).actionBar;
                if (!aVar2.D() && !zp3Var.j2 && !zp3Var.K3.c()) {
                    if (i2 > 0 && zp3Var.F3() && zp3Var.i0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.W(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    zp3Var.U = true;
                    View view4 = zp3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        ro3 ro3Var = zp3Var.K3;
        if (ro3Var != null && ro3Var.c() && (vp3Var = yp3Var.a) != null) {
            vp3Var.invalidate();
        }
        oo3 oo3Var = zp3Var.I0;
        if (oo3Var != null && oo3Var.getPremiumHint() != null && zp3Var.I0.getPremiumHint().c0) {
            zp3Var.I0.getPremiumHint().f(true);
        }
        ?? F3 = zp3Var.F3();
        View childAt2 = yp3Var.a.getChildAt(F3 == true ? 1 : 0);
        zp3Var.e.a(i7 > F3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - zp3Var.R) + ((float) an.M(5.0f)) < ((float) yp3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (kx3Var = zp3Var.u4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        kx3Var.f(i, i2);
    }
}
