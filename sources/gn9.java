// default package

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class gn9 {
    public final hn9 a = new hn9();
    public boolean b = false;

    public void B(in9 in9Var) {
        this.a.registerObserver(in9Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            wzb.b("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final co9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = gkc.a;
            Trace.beginSection("RV CreateView");
            co9 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = gkc.a;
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

    public void w(co9 co9Var, int i, List list) {
        t(co9Var, i);
    }

    public co9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        br0 br0Var = new br0(context);
        br0Var.setOrientation(0);
        br0Var.setPadding(cm.M(16.0f), cm.M(8.0f), cm.M(16.0f), cm.M(8.0f));
        ac acVar = new ac(context, (byte) 13);
        br0Var.b = acVar;
        v18.i(acVar);
        acVar.setTextSize(1, 16.0f);
        int i2 = j6c.A6;
        m7c.X(acVar, i2, null);
        acVar.setTag(Integer.valueOf(i2));
        acVar.setMaxLines(2);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        br0Var.addView(acVar, zdf.q(-1, -2, 1.0f, 16, 0, 0, cm.M(8.0f), 0));
        TextView textView = new TextView(context);
        br0Var.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = j6c.s6;
        m7c.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        br0Var.addView(textView, zdf.p(-2, -2, 0.0f, 16));
        br0Var.setLayoutParams(new on9(-1, -2));
        return new lm9(br0Var);
    }

    public void A(co9 co9Var) {
    }

    public void y(co9 co9Var) {
    }

    public void z(co9 co9Var) {
    }

    public void t(co9 co9Var, int i) {
    }
}
