// default package

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class bc9 {
    public final cc9 a = new cc9();
    public boolean b = false;

    public void B(dc9 dc9Var) {
        this.a.registerObserver(dc9Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            qmb.g("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final yc9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = q6c.a;
            Trace.beginSection("RV CreateView");
            yc9 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = q6c.a;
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

    public void l(int i, int i2) {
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

    public void v(yc9 yc9Var, int i, List list) {
        t(yc9Var, i);
    }

    public yc9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        np0 np0Var = new np0(context);
        np0Var.setOrientation(0);
        np0Var.setPadding(gl.M(16.0f), gl.M(8.0f), gl.M(16.0f), gl.M(8.0f));
        wb wbVar = new wb(context, (byte) 13);
        np0Var.b = wbVar;
        nr7.i(wbVar);
        wbVar.setTextSize(1, 16.0f);
        int i2 = ctb.G6;
        aub.X(wbVar, i2, null);
        wbVar.setTag(Integer.valueOf(i2));
        wbVar.setMaxLines(2);
        wbVar.setEllipsize(TextUtils.TruncateAt.END);
        np0Var.addView(wbVar, uxe.q(-1, -2, 1.0f, 16, 0, 0, gl.M(8.0f), 0));
        TextView textView = new TextView(context);
        np0Var.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = ctb.y6;
        aub.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        np0Var.addView(textView, uxe.p(-2, -2, 0.0f, 16));
        np0Var.setLayoutParams(new kc9(-1, -2));
        return new db9(np0Var);
    }

    public void A(yc9 yc9Var) {
    }

    public void y(yc9 yc9Var) {
    }

    public void z(yc9 yc9Var) {
    }

    public void t(yc9 yc9Var, int i) {
    }
}
