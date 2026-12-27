// default package

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class to9 {
    public final uo9 a = new uo9();
    public boolean b = false;

    public void B(vo9 vo9Var) {
        this.a.registerObserver(vo9Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            dld.b("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final pp9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = o5e.a;
            Trace.beginSection("RV CreateView");
            pp9 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = o5e.a;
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

    public void w(pp9 pp9Var, int i, List list) {
        t(pp9Var, i);
    }

    public pp9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        wr0 wr0Var = new wr0(context);
        wr0Var.setOrientation(0);
        wr0Var.setPadding(an.M(16.0f), an.M(8.0f), an.M(16.0f), an.M(8.0f));
        ac acVar = new ac(context, (byte) 13);
        wr0Var.b = acVar;
        e38.i(acVar);
        acVar.setTextSize(1, 16.0f);
        int i2 = ord.A6;
        qsd.X(acVar, i2, null);
        acVar.setTag(Integer.valueOf(i2));
        acVar.setMaxLines(2);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        wr0Var.addView(acVar, tzg.q(-1, -2, 1.0f, 16, 0, 0, an.M(8.0f), 0));
        TextView textView = new TextView(context);
        wr0Var.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = ord.s6;
        qsd.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        wr0Var.addView(textView, tzg.p(-2, -2, 0.0f, 16));
        wr0Var.setLayoutParams(new bp9(-1, -2));
        return new yn9(wr0Var);
    }

    public void A(pp9 pp9Var) {
    }

    public void y(pp9 pp9Var) {
    }

    public void z(pp9 pp9Var) {
    }

    public void t(pp9 pp9Var, int i) {
    }
}
