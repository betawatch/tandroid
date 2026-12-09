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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class l87 {
    public final Context a;
    public final y77 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public r87 h;
    public i87 i;
    public j87 j;
    public int f = 8388611;
    public final j87 k = new j87(this);

    public l87(Context context, y77 y77Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = y77Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final i87 a() {
        i87 i87Var = this.i;
        if (i87Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            k87.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                i87Var = new qe1(context2, this.e, this.d, this.c);
            } else {
                i87Var = new fza(context2, this.b, this.e, this.d, this.c);
            }
            i87Var.l(this.b);
            i87Var.r(this.k);
            i87Var.n(this.e);
            i87Var.h(this.h);
            i87Var.o(this.g);
            i87Var.p(this.f);
            this.i = i87Var;
        }
        return i87Var;
    }

    public final boolean b() {
        i87 i87Var = this.i;
        return i87Var != null && i87Var.a();
    }

    public void c() {
        this.i = null;
        j87 j87Var = this.j;
        if (j87Var != null) {
            j87Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        i87 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = aqc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.g();
    }
}
