// default package

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class lg9 {
    public final mg9 a = new mg9();
    public boolean b = false;

    public void B(ng9 ng9Var) {
        this.a.registerObserver(ng9Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            vrb.b("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final hh9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = xbc.a;
            Trace.beginSection("RV CreateView");
            hh9 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = xbc.a;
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

    public void u(hh9 hh9Var, int i, List list) {
        t(hh9Var, i);
    }

    public hh9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        lq0 lq0Var = new lq0(context);
        lq0Var.setOrientation(0);
        lq0Var.setPadding(bm.M(16.0f), bm.M(8.0f), bm.M(16.0f), bm.M(8.0f));
        ac acVar = new ac(context, (byte) 13);
        lq0Var.b = acVar;
        uv7.i(acVar);
        acVar.setTextSize(1, 16.0f);
        int i2 = gyb.A6;
        izb.X(acVar, i2, null);
        acVar.setTag(Integer.valueOf(i2));
        acVar.setMaxLines(2);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        lq0Var.addView(acVar, l3f.q(-1, -2, 1.0f, 16, 0, 0, bm.M(8.0f), 0));
        TextView textView = new TextView(context);
        lq0Var.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = gyb.s6;
        izb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        lq0Var.addView(textView, l3f.p(-2, -2, 0.0f, 16));
        lq0Var.setLayoutParams(new tg9(-1, -2));
        return new qf9(lq0Var);
    }

    public void A(hh9 hh9Var) {
    }

    public void y(hh9 hh9Var) {
    }

    public void z(hh9 hh9Var) {
    }

    public void t(hh9 hh9Var, int i) {
    }
}
