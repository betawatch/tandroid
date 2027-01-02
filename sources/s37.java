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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class s37 {
    public final Context a;
    public final f37 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public y37 h;
    public p37 i;
    public q37 j;
    public int f = 8388611;
    public final q37 k = new q37(this);

    public s37(Context context, f37 f37Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = f37Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final p37 a() {
        p37 p37Var = this.i;
        if (p37Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            r37.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                p37Var = new be1(context2, this.e, this.d, this.c);
            } else {
                p37Var = new cpa(context2, this.b, this.e, this.d, this.c);
            }
            p37Var.l(this.b);
            p37Var.r(this.k);
            p37Var.n(this.e);
            p37Var.g(this.h);
            p37Var.o(this.g);
            p37Var.p(this.f);
            this.i = p37Var;
        }
        return p37Var;
    }

    public final boolean b() {
        p37 p37Var = this.i;
        return p37Var != null && p37Var.a();
    }

    public void c() {
        this.i = null;
        q37 q37Var = this.j;
        if (q37Var != null) {
            q37Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        p37 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = eqf.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.e();
    }
}
