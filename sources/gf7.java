// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class gf7 {
    public final Context a;
    public final te7 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public mf7 h;
    public df7 i;
    public ef7 j;
    public int f = 8388611;
    public final ef7 k = new ef7(this);

    public gf7(Context context, te7 te7Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = te7Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final df7 a() {
        df7 df7Var = this.i;
        if (df7Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            ff7.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                df7Var = new dg1(context2, this.e, this.d, this.c);
            } else {
                df7Var = new y8b(context2, this.b, this.e, this.d, this.c);
            }
            df7Var.l(this.b);
            df7Var.r(this.k);
            df7Var.n(this.e);
            df7Var.h(this.h);
            df7Var.o(this.g);
            df7Var.p(this.f);
            this.i = df7Var;
        }
        return df7Var;
    }

    public final boolean b() {
        df7 df7Var = this.i;
        return df7Var != null && df7Var.a();
    }

    public void c() {
        this.i = null;
        ef7 ef7Var = this.j;
        if (ef7Var != null) {
            ef7Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        df7 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = dme.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.f();
    }
}
