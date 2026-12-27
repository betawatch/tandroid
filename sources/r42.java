// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class r42 extends View {
    public final int a;
    public final ta3 b;
    public final bd5 c;
    public final bd5 d;
    public int e;
    public int f;

    public r42(Context context, int i, ta3 ta3Var) {
        super(context);
        this.c = new bd5(2);
        this.d = new bd5(2);
        this.e = -1;
        this.f = -1;
        this.b = ta3Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = dme.a;
        h8f a = wle.a(this);
        return a != null ? an.J0(a, false).b : an.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        int M = an.M(12.0f) + statusBarInset;
        bd5 bd5Var = this.c;
        bd5Var.c(M, 0);
        bd5Var.setBounds(0, 0, width, an.M(52.0f) + statusBarInset);
        bd5 bd5Var2 = this.d;
        bd5Var2.c(statusBarInset / 3, 0);
        bd5Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        ta3 ta3Var = this.b;
        int q1 = fqd.q1(0.5f, fqd.u0(i, ta3Var));
        bd5 bd5Var = this.c;
        bd5Var.b(q1);
        bd5Var.draw(canvas);
        int q12 = fqd.q1(0.95f, fqd.u0(i, ta3Var));
        bd5 bd5Var2 = this.d;
        bd5Var2.b(q12);
        bd5Var2.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
