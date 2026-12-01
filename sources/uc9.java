// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class uc9 {
    public int a = -1;
    public RecyclerView b;
    public jc9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final tc9 g;
    public boolean h;

    public uc9() {
        tc9 tc9Var = new tc9();
        tc9Var.d = -1;
        tc9Var.f = false;
        tc9Var.g = 0;
        tc9Var.a = 0;
        tc9Var.b = 0;
        tc9Var.c = TLObject.FLAG_31;
        tc9Var.e = null;
        this.g = tc9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        jc9 jc9Var = this.c;
        if (jc9Var instanceof b86) {
            return ((b86) jc9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b86.class.getCanonicalName());
        return null;
    }

    public final void c(int i, int i2) {
        PointF a;
        RecyclerView recyclerView = this.b;
        if (this.a == -1 || recyclerView == null) {
            h();
        }
        if (this.d && this.f == null && this.c != null && (a = a(this.a)) != null) {
            float f = a.x;
            if (f != 0.0f || a.y != 0.0f) {
                recyclerView.y0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        tc9 tc9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.T(view) == this.a) {
                View view2 = this.f;
                vc9 vc9Var = recyclerView.v0;
                g(view2, tc9Var);
                tc9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            vc9 vc9Var2 = recyclerView.v0;
            d(i, i2, tc9Var);
            boolean z = tc9Var.d >= 0;
            tc9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, tc9 tc9Var);

    public abstract void f();

    public abstract void g(View view, tc9 tc9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.v0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            jc9 jc9Var = this.c;
            if (jc9Var.e == this) {
                jc9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
