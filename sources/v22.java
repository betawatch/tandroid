// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class v22 extends View {
    public final int a;
    public final w73 b;
    public final g55 c;
    public final g55 d;
    public int e;
    public int f;

    public v22(Context context, int i, w73 w73Var) {
        super(context);
        this.c = new g55(2);
        this.d = new g55(2);
        this.e = -1;
        this.f = -1;
        this.b = w73Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = zoc.a;
        tad a = soc.a(this);
        return a != null ? pl.I0(a, false).b : pl.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        int M = pl.M(12.0f) + statusBarInset;
        g55 g55Var = this.c;
        g55Var.c(M, 0);
        g55Var.setBounds(0, 0, width, pl.M(52.0f) + statusBarInset);
        g55 g55Var2 = this.d;
        g55Var2.c(statusBarInset / 3, 0);
        g55Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        w73 w73Var = this.b;
        int p1 = lvb.p1(0.5f, lvb.v0(i, w73Var));
        g55 g55Var = this.c;
        g55Var.b(p1);
        g55Var.draw(canvas);
        int p12 = lvb.p1(0.95f, lvb.v0(i, w73Var));
        g55 g55Var2 = this.d;
        g55Var2.b(p12);
        g55Var2.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}
