// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class u22 extends View {
    public final int a;
    public final x73 b;
    public final z85 c;
    public final z85 d;
    public int e;
    public int f;

    public u22(Context context, int i, x73 x73Var) {
        super(context);
        this.c = new z85(2);
        this.d = new z85(2);
        this.e = -1;
        this.f = -1;
        this.b = x73Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = fef.a;
        g0g a = ydf.a(this);
        return a != null ? nm.J0(a, false).b : nm.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        int M = nm.M(12.0f) + statusBarInset;
        z85 z85Var = this.c;
        z85Var.c(M, 0);
        z85Var.setBounds(0, 0, width, nm.M(52.0f) + statusBarInset);
        z85 z85Var2 = this.d;
        z85Var2.c(statusBarInset / 3, 0);
        z85Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        x73 x73Var = this.b;
        int q1 = aje.q1(0.5f, aje.u0(i, x73Var));
        z85 z85Var = this.c;
        z85Var.b(q1);
        z85Var.draw(canvas);
        int q12 = aje.q1(0.95f, aje.u0(i, x73Var));
        z85 z85Var2 = this.d;
        z85Var2.b(q12);
        z85Var2.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
