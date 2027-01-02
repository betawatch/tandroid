// default package

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class i89 {
    public mq6 a;
    public ArrayList b;
    public short c;
    public short d;
    public short e;
    public short f;
    public short g;
    public Interpolator h;
    public Interpolator i;
    public Interpolator j;
    public Interpolator k;
    public short l;

    public static int b(z89 z89Var) {
        int i = z89Var.l;
        int i2 = i & 14;
        if (z89Var.h()) {
            return 4;
        }
        if ((i & 4) != 0) {
            return i2;
        }
        int i3 = z89Var.d;
        int b = z89Var.b();
        return (i3 == -1 || b == -1 || i3 == b) ? i2 : i2 | 2048;
    }

    public abstract boolean a(z89 z89Var, a29 a29Var, a29 a29Var2);

    public boolean c(z89 z89Var, List list) {
        return z89Var.a instanceof al3;
    }

    public final void d(z89 z89Var) {
        mq6 mq6Var = this.a;
        if (mq6Var != null) {
            RecyclerView recyclerView = (RecyclerView) mq6Var.b;
            boolean z = true;
            z89Var.q(true);
            View view = z89Var.a;
            if (z89Var.j != null && z89Var.k == null) {
                z89Var.j = null;
            }
            z89Var.k = null;
            if ((z89Var.l & 16) == 0) {
                bh2 bh2Var = recyclerView.b;
                recyclerView.F0();
                yy6 yy6Var = recyclerView.e;
                mg2 mg2Var = (mg2) yy6Var.c;
                dk8 dk8Var = (dk8) yy6Var.b;
                int indexOfChild = ((RecyclerView) dk8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    yy6Var.y0(view);
                } else if (mg2Var.C(indexOfChild)) {
                    mg2Var.H(indexOfChild);
                    yy6Var.y0(view);
                    dk8Var.f3(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    z89 X = RecyclerView.X(view);
                    bh2Var.l(X);
                    bh2Var.i(X);
                }
                recyclerView.G0(!z);
                if (z || !z89Var.l()) {
                    return;
                }
                recyclerView.removeDetachedView(view, false);
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            b79 b79Var = (b79) arrayList.get(i);
            b79Var.a.g(b79Var.b, b79Var.c, b79Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(z89 z89Var);

    public abstract void g();

    public long h() {
        return this.c;
    }

    public long i() {
        return Math.max(this.f, this.g);
    }

    public long j() {
        return this.e;
    }

    public abstract boolean k();

    public a29 l(w89 w89Var, z89 z89Var, int i, List list) {
        a29 a29Var = new a29((byte) 5);
        View view = z89Var.a;
        a29Var.b = view.getLeft();
        a29Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return a29Var;
    }

    public abstract void m();

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public final void n(long j) {
        ?? r1 = (int) j;
        this.c = r1;
        this.e = r1;
        this.d = r1;
        this.f = r1;
        this.g = r1;
    }

    public final void o(Interpolator interpolator) {
        this.h = interpolator;
        this.i = interpolator;
        this.j = interpolator;
        this.k = interpolator;
    }
}
