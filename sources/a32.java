// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class a32 extends View {
    public final int a;
    public final b83 b;
    public final m55 c;
    public final m55 d;
    public int e;
    public int f;

    public a32(Context context, int i, b83 b83Var) {
        super(context);
        this.c = new m55(2);
        this.d = new m55(2);
        this.e = -1;
        this.f = -1;
        this.b = b83Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = gpc.a;
        zad a = zoc.a(this);
        return a != null ? ul.I0(a, false).b : ul.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        int M = ul.M(12.0f) + statusBarInset;
        m55 m55Var = this.c;
        m55Var.c(M, 0);
        m55Var.setBounds(0, 0, width, ul.M(52.0f) + statusBarInset);
        m55 m55Var2 = this.d;
        m55Var2.c(statusBarInset / 3, 0);
        m55Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        b83 b83Var = this.b;
        int r1 = svb.r1(0.5f, svb.w0(i, b83Var));
        m55 m55Var = this.c;
        m55Var.b(r1);
        m55Var.draw(canvas);
        int r12 = svb.r1(0.95f, svb.w0(i, b83Var));
        m55 m55Var2 = this.d;
        m55Var2.b(r12);
        m55Var2.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
