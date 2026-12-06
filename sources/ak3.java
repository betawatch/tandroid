// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ak3 extends ue9 {
    public boolean a;
    public final /* synthetic */ wl3 b;
    public final /* synthetic */ xl3 c;

    public ak3(xl3 xl3Var, wl3 wl3Var) {
        this.c = xl3Var;
        this.b = wl3Var;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        xl3 xl3Var = this.c;
        if (i == 1) {
            this.a = true;
            xl3Var.g3 = true;
            cq cqVar = xl3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) cqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) cqVar.c).cancel();
                cqVar.c = null;
            }
            if (xl3Var.Y.r.getText().length() == 0 && xl3Var.Y.r.hasFocus()) {
                ul.v1(xl3Var.Y.r);
                xl3Var.Y.r.clearFocus();
            }
        } else {
            xl3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            xl3Var.g2 = false;
            boolean z2 = xl3Var.d1;
            wl3 wl3Var = this.b;
            if (z2) {
                xl3Var.d1 = false;
                if (xl3Var.f1) {
                    tl3 tl3Var = wl3Var.a;
                    int i2 = tl3.D3;
                    tl3Var.K1();
                    xl3Var.f1 = false;
                }
                wl3Var.d.f();
            }
            xl3Var.I2(wl3Var);
        }
        z = ((e) xl3Var).isPaused;
        if (z) {
            return;
        }
        xl3Var.w4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        at3 at3Var;
        tl3 tl3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        wl3 wl3Var = this.b;
        wj3 wj3Var = wl3Var.y;
        int i3 = -i2;
        ArrayList arrayList = wj3Var.x;
        ArrayList arrayList2 = wj3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((ef9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((ef9) arrayList.get(i5)).a;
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
        xl3 xl3Var = this.c;
        xl3Var.L2(wl3Var);
        xl3Var.R = true;
        View view3 = xl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (xl3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            ef9 L = recyclerView.L(i7);
            if (!xl3Var.x3() || (L != null && L.b() >= 0)) {
                int top = L != null ? L.a.getTop() : 0;
                int i9 = xl3Var.a2;
                if (i9 == i7) {
                    int i10 = xl3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && xl3Var.c2 && (z || xl3Var.g3)) {
                            xl3Var.A3(z);
                        }
                        xl3Var.a2 = i7;
                        xl3Var.b2 = top;
                        xl3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    xl3Var.A3(z);
                }
                xl3Var.a2 = i7;
                xl3Var.b2 = top;
                xl3Var.c2 = true;
            }
        }
        if (!xl3Var.L && recyclerView == xl3Var.f0[0].a && !xl3Var.l2) {
            aVar = ((e) xl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) xl3Var).actionBar;
                if (!aVar2.C() && !xl3Var.g2 && !xl3Var.H3.c()) {
                    if (i2 > 0 && xl3Var.x3() && xl3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    xl3Var.R = true;
                    View view4 = xl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        pk3 pk3Var = xl3Var.H3;
        if (pk3Var != null && pk3Var.c() && (tl3Var = wl3Var.a) != null) {
            tl3Var.invalidate();
        }
        mk3 mk3Var = xl3Var.F0;
        if (mk3Var != null && mk3Var.getPremiumHint() != null && xl3Var.F0.getPremiumHint().W) {
            xl3Var.F0.getPremiumHint().f(true);
        }
        ?? x3 = xl3Var.x3();
        View childAt2 = wl3Var.a.getChildAt(x3 == true ? 1 : 0);
        xl3Var.e.a(i7 > x3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - xl3Var.O) + ((float) ul.M(5.0f)) < ((float) wl3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (at3Var = xl3Var.r4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        at3Var.f(i, i2);
    }
}
