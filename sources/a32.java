// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class a32 extends View {
    public final int a;
    public final s83 b;
    public final j75 c;
    public final j75 d;
    public int e;
    public int f;

    public a32(Context context, int i, s83 s83Var) {
        super(context);
        this.c = new j75(2);
        this.d = new j75(2);
        this.e = -1;
        this.f = -1;
        this.b = s83Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = trc.a;
        pdd a = mrc.a(this);
        return a != null ? bm.I0(a, false).b : bm.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        int M = bm.M(12.0f) + statusBarInset;
        j75 j75Var = this.c;
        j75Var.c(M, 0);
        j75Var.setBounds(0, 0, width, bm.M(52.0f) + statusBarInset);
        j75 j75Var2 = this.d;
        j75Var2.c(statusBarInset / 3, 0);
        j75Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        s83 s83Var = this.b;
        int p1 = eyb.p1(0.5f, eyb.u0(i, s83Var));
        j75 j75Var = this.c;
        j75Var.b(p1);
        j75Var.draw(canvas);
        int p12 = eyb.p1(0.95f, eyb.u0(i, s83Var));
        j75 j75Var2 = this.d;
        j75Var2.b(p12);
        j75Var2.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
