// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class i22 extends View {
    public final int a;
    public final d73 b;
    public final d45 c;
    public final d45 d;
    public int e;
    public int f;

    public i22(Context context, int i, d73 d73Var) {
        super(context);
        this.c = new d45(2);
        this.d = new d45(2);
        this.e = -1;
        this.f = -1;
        this.b = d73Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = lmc.a;
        e8d a = emc.a(this);
        return a != null ? gl.I0(a, false).b : gl.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        int M = gl.M(12.0f) + statusBarInset;
        d45 d45Var = this.c;
        d45Var.c(M, 0);
        d45Var.setBounds(0, 0, width, gl.M(52.0f) + statusBarInset);
        d45 d45Var2 = this.d;
        d45Var2.c(statusBarInset / 3, 0);
        d45Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        d73 d73Var = this.b;
        int p1 = ctb.p1(0.5f, ctb.v0(i, d73Var));
        d45 d45Var = this.c;
        d45Var.b(p1);
        d45Var.draw(canvas);
        int p12 = ctb.p1(0.95f, ctb.v0(i, d73Var));
        d45 d45Var2 = this.d;
        d45Var2.b(p12);
        d45Var2.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
