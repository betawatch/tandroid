// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ja9 {
    public int a = -1;
    public RecyclerView b;
    public y99 c;
    public boolean d;
    public boolean e;
    public View f;
    public final ia9 g;
    public boolean h;

    public ja9() {
        ia9 ia9Var = new ia9();
        ia9Var.d = -1;
        ia9Var.f = false;
        ia9Var.g = 0;
        ia9Var.a = 0;
        ia9Var.b = 0;
        ia9Var.c = TLObject.FLAG_31;
        ia9Var.e = null;
        this.g = ia9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        y99 y99Var = this.c;
        if (y99Var instanceof a66) {
            return ((a66) y99Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + a66.class.getCanonicalName());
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
                recyclerView.x0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        ia9 ia9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.T(view) == this.a) {
                View view2 = this.f;
                ka9 ka9Var = recyclerView.v0;
                g(view2, ia9Var);
                ia9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            ka9 ka9Var2 = recyclerView.v0;
            d(i, i2, ia9Var);
            boolean z = ia9Var.d >= 0;
            ia9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, ia9 ia9Var);

    public abstract void f();

    public abstract void g(View view, ia9 ia9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.v0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            y99 y99Var = this.c;
            if (y99Var.e == this) {
                y99Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
