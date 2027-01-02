// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pa2 {
    public final RecyclerView a;

    public /* synthetic */ pa2(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public final void a(z89 z89Var, a29 a29Var, a29 a29Var2) {
        int i;
        int i2;
        boolean z;
        z89 W;
        int i3;
        RecyclerView recyclerView = this.a;
        recyclerView.b.l(z89Var);
        recyclerView.h(z89Var);
        z89Var.q(false);
        lka lkaVar = (lka) recyclerView.g0;
        lkaVar.getClass();
        int i4 = a29Var.b;
        int i5 = a29Var.c;
        View view = z89Var.a;
        if (a29Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = a29Var2.b;
            i = a29Var2.c;
            i2 = i6;
        }
        if (z89Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = z89Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            z89Var.i = (z89Var.h - i8) + (i8 * 1000);
            lkaVar.s(z89Var, a29Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = lkaVar.r(z89Var, a29Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.r0();
        }
    }

    public final void b(z89 z89Var) {
        RecyclerView recyclerView = this.a;
        k89 k89Var = recyclerView.y;
        View view = z89Var.a;
        bh2 bh2Var = recyclerView.b;
        yy6 yy6Var = k89Var.a;
        dk8 dk8Var = (dk8) yy6Var.b;
        int indexOfChild = ((RecyclerView) dk8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((mg2) yy6Var.c).H(indexOfChild)) {
                yy6Var.y0(view);
            }
            dk8Var.f3(indexOfChild);
        }
        bh2Var.h(view);
    }
}
