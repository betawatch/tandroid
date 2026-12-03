// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class kd9 {
    public int a = -1;
    public RecyclerView b;
    public zc9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final jd9 g;
    public boolean h;

    public kd9() {
        jd9 jd9Var = new jd9();
        jd9Var.d = -1;
        jd9Var.f = false;
        jd9Var.g = 0;
        jd9Var.a = 0;
        jd9Var.b = 0;
        jd9Var.c = TLObject.FLAG_31;
        jd9Var.e = null;
        this.g = jd9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        zc9 zc9Var = this.c;
        if (zc9Var instanceof u86) {
            return ((u86) zc9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + u86.class.getCanonicalName());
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
        jd9 jd9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.T(view) == this.a) {
                View view2 = this.f;
                ld9 ld9Var = recyclerView.v0;
                g(view2, jd9Var);
                jd9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            ld9 ld9Var2 = recyclerView.v0;
            d(i, i2, jd9Var);
            boolean z = jd9Var.d >= 0;
            jd9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, jd9 jd9Var);

    public abstract void f();

    public abstract void g(View view, jd9 jd9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.v0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            zc9 zc9Var = this.c;
            if (zc9Var.e == this) {
                zc9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
