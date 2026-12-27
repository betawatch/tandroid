// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class s42 extends View {
    public final int a;
    public final ua3 b;
    public final cd5 c;
    public final cd5 d;
    public int e;
    public int f;

    public s42(Context context, int i, ua3 ua3Var) {
        super(context);
        this.c = new cd5(2);
        this.d = new cd5(2);
        this.e = -1;
        this.f = -1;
        this.b = ua3Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = sne.a;
        w9f a = lne.a(this);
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
        cd5 cd5Var = this.c;
        cd5Var.c(M, 0);
        cd5Var.setBounds(0, 0, width, an.M(52.0f) + statusBarInset);
        cd5 cd5Var2 = this.d;
        cd5Var2.c(statusBarInset / 3, 0);
        cd5Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        ua3 ua3Var = this.b;
        int q1 = ord.q1(0.5f, ord.u0(i, ua3Var));
        cd5 cd5Var = this.c;
        cd5Var.b(q1);
        cd5Var.draw(canvas);
        int q12 = ord.q1(0.95f, ord.u0(i, ua3Var));
        cd5 cd5Var2 = this.d;
        cd5Var2.b(q12);
        cd5Var2.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
