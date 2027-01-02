// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class e12 extends View {
    public final int a;
    public final e53 b;
    public final j45 c;
    public final j45 d;
    public int e;
    public int f;

    public e12(Context context, int i, e53 e53Var) {
        super(context);
        this.c = new j45(2);
        this.d = new j45(2);
        this.e = -1;
        this.f = -1;
        this.b = e53Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = eqf.a;
        mbg a = xpf.a(this);
        return a != null ? pm.J0(a, false).b : pm.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        int M = pm.M(12.0f) + statusBarInset;
        j45 j45Var = this.c;
        j45Var.c(M, 0);
        j45Var.setBounds(0, 0, width, pm.M(52.0f) + statusBarInset);
        j45 j45Var2 = this.d;
        j45Var2.c(statusBarInset / 3, 0);
        j45Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        e53 e53Var = this.b;
        int q1 = eve.q1(0.5f, eve.u0(i, e53Var));
        j45 j45Var = this.c;
        j45Var.b(q1);
        j45Var.draw(canvas);
        int q12 = eve.q1(0.95f, eve.u0(i, e53Var));
        j45 j45Var2 = this.d;
        j45Var2.b(q12);
        j45Var2.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
