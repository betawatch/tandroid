// default package

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class gi9 {
    public final hi9 a = new hi9();
    public boolean b = false;

    public void B(ii9 ii9Var) {
        this.a.registerObserver(ii9Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            cub.b("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final cj9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = mec.a;
            Trace.beginSection("RV CreateView");
            cj9 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = mec.a;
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

    public void w(cj9 cj9Var, int i, List list) {
        t(cj9Var, i);
    }

    public cj9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        jq0 jq0Var = new jq0(context);
        jq0Var.setOrientation(0);
        jq0Var.setPadding(bm.M(16.0f), bm.M(8.0f), bm.M(16.0f), bm.M(8.0f));
        ac acVar = new ac(context, (byte) 13);
        jq0Var.b = acVar;
        xw7.i(acVar);
        acVar.setTextSize(1, 16.0f);
        int i2 = p0c.A6;
        r1c.X(acVar, i2, null);
        acVar.setTag(Integer.valueOf(i2));
        acVar.setMaxLines(2);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        jq0Var.addView(acVar, n6f.q(-1, -2, 1.0f, 16, 0, 0, bm.M(8.0f), 0));
        TextView textView = new TextView(context);
        jq0Var.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = p0c.s6;
        r1c.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        jq0Var.addView(textView, n6f.p(-2, -2, 0.0f, 16));
        jq0Var.setLayoutParams(new oi9(-1, -2));
        return new lh9(jq0Var);
    }

    public void A(cj9 cj9Var) {
    }

    public void y(cj9 cj9Var) {
    }

    public void z(cj9 cj9Var) {
    }

    public void t(cj9 cj9Var, int i) {
    }
}
