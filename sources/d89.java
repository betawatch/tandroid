// default package

import android.os.Trace;
import android.view.ViewGroup;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class d89 {
    public final e89 a = new e89();
    public boolean b = false;

    public void B(f89 f89Var) {
        this.a.registerObserver(f89Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            fce.b("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final z89 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = e8f.a;
            Trace.beginSection("RV CreateView");
            z89 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = e8f.a;
            Trace.endSection();
            throw th;
        }
    }

    public int b() {
        return 5;
    }

    public long c(int i) {
        return -1L;
    }

    public int d(int i) {
        return 0;
    }

    public int e() {
        return b();
    }

    public void f() {
        this.a.b();
    }

    public void g(int i) {
        this.a.d(i, 1, null);
    }

    public final void h(int i, Object obj) {
        this.a.d(i, 1, obj);
    }

    public void i(int i) {
        this.a.e(i, 1);
    }

    public void j(int i, int i2) {
        this.a.c(i, i2);
    }

    public void m(int i, int i2) {
        this.a.d(i, i2, null);
    }

    public void o(int i, int i2, Object obj) {
        this.a.d(i, i2, obj);
    }

    public void p(int i, int i2) {
        this.a.e(i, i2);
    }

    public void q(int i, int i2) {
        this.a.f(i, i2);
    }

    public void s(int i) {
        this.a.f(i, 1);
    }

    public void w(z89 z89Var, int i, List list) {
        t(z89Var, i);
    }

    public z89 x(ViewGroup viewGroup, int i) {
        yy7 yy7Var = new yy7(viewGroup.getContext());
        yy7Var.setLayoutParams(new l89(-1, -2));
        return new k79(yy7Var);
    }

    public void A(z89 z89Var) {
    }

    public void y(z89 z89Var) {
    }

    public void z(z89 z89Var) {
    }

    public void t(z89 z89Var, int i) {
    }
}
