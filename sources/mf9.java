// default package

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class mf9 {
    public final nf9 a = new nf9();
    public boolean b = false;

    public void B(of9 of9Var) {
        this.a.registerObserver(of9Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            bqb.d("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final ig9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = z9c.a;
            Trace.beginSection("RV CreateView");
            ig9 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = z9c.a;
            Trace.endSection();
            throw th;
        }
    }

    public int b() {
        return 14;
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

    public void n(int i, int i2, Object obj) {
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

    public void u(ig9 ig9Var, int i, List list) {
        t(ig9Var, i);
    }

    public ig9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        kq0 kq0Var = new kq0(context);
        kq0Var.setOrientation(0);
        kq0Var.setPadding(bm.M(16.0f), bm.M(8.0f), bm.M(16.0f), bm.M(8.0f));
        ac acVar = new ac(context, (byte) 13);
        kq0Var.b = acVar;
        dv7.i(acVar);
        acVar.setTextSize(1, 16.0f);
        int i2 = nwb.G6;
        lxb.X(acVar, i2, null);
        acVar.setTag(Integer.valueOf(i2));
        acVar.setMaxLines(2);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        kq0Var.addView(acVar, k1f.q(-1, -2, 1.0f, 16, 0, 0, bm.M(8.0f), 0));
        TextView textView = new TextView(context);
        kq0Var.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = nwb.y6;
        lxb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        kq0Var.addView(textView, k1f.p(-2, -2, 0.0f, 16));
        kq0Var.setLayoutParams(new uf9(-1, -2));
        return new re9(kq0Var);
    }

    public void A(ig9 ig9Var) {
    }

    public void y(ig9 ig9Var) {
    }

    public void z(ig9 ig9Var) {
    }

    public void t(ig9 ig9Var, int i) {
    }
}
