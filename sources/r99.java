// default package

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class r99 {
    public final s99 a = new s99();
    public boolean b = false;

    public void B(t99 t99Var) {
        this.a.registerObserver(t99Var);
    }

    public final void C(boolean z) {
        if (this.a.a()) {
            wtb.i("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public final na9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = e4c.a;
            Trace.beginSection("RV CreateView");
            na9 x = x(viewGroup, i);
            if (x.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            x.f = i;
            Trace.endSection();
            return x;
        } catch (Throwable th) {
            int i3 = e4c.a;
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

    public void u(na9 na9Var, int i, List list) {
        t(na9Var, i);
    }

    public na9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        cp0 cp0Var = new cp0(context);
        cp0Var.setOrientation(0);
        cp0Var.setPadding(gl.M(16.0f), gl.M(8.0f), gl.M(16.0f), gl.M(8.0f));
        wb wbVar = new wb(context, (byte) 13);
        cp0Var.b = wbVar;
        ep7.i(wbVar);
        wbVar.setTextSize(1, 16.0f);
        int i2 = pqb.G6;
        nrb.X(wbVar, i2, null);
        wbVar.setTag(Integer.valueOf(i2));
        wbVar.setMaxLines(2);
        wbVar.setEllipsize(TextUtils.TruncateAt.END);
        cp0Var.addView(wbVar, que.q(-1, -2, 1.0f, 16, 0, 0, gl.M(8.0f), 0));
        TextView textView = new TextView(context);
        cp0Var.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = pqb.y6;
        nrb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        cp0Var.addView(textView, que.p(-2, -2, 0.0f, 16));
        cp0Var.setLayoutParams(new z99(-1, -2));
        return new v89(cp0Var);
    }

    public void A(na9 na9Var) {
    }

    public void y(na9 na9Var) {
    }

    public void z(na9 na9Var) {
    }

    public void t(na9 na9Var, int i) {
    }
}
