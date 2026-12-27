// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class mo9 {
    public int a = -1;
    public RecyclerView b;
    public bo9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final lo9 g;
    public boolean h;

    public mo9() {
        lo9 lo9Var = new lo9();
        lo9Var.d = -1;
        lo9Var.f = false;
        lo9Var.g = 0;
        lo9Var.a = 0;
        lo9Var.b = 0;
        lo9Var.c = TLObject.FLAG_31;
        lo9Var.e = null;
        this.g = lo9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        bo9 bo9Var = this.c;
        if (bo9Var instanceof vh6) {
            return ((vh6) bo9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + vh6.class.getCanonicalName());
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
                recyclerView.A0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        lo9 lo9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.V(view) == this.a) {
                View view2 = this.f;
                no9 no9Var = recyclerView.y0;
                g(view2, lo9Var);
                lo9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            no9 no9Var2 = recyclerView.y0;
            d(i, i2, lo9Var);
            boolean z = lo9Var.d >= 0;
            lo9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.v0.a();
            }
        }
    }

    public abstract void d(int i, int i2, lo9 lo9Var);

    public abstract void f();

    public abstract void g(View view, lo9 lo9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.y0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            bo9 bo9Var = this.c;
            if (bo9Var.e == this) {
                bo9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
