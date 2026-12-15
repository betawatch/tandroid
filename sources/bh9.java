// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class bh9 {
    public int a = -1;
    public RecyclerView b;
    public qg9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final ah9 g;
    public boolean h;

    public bh9() {
        ah9 ah9Var = new ah9();
        ah9Var.d = -1;
        ah9Var.f = false;
        ah9Var.g = 0;
        ah9Var.a = 0;
        ah9Var.b = 0;
        ah9Var.c = TLObject.FLAG_31;
        ah9Var.e = null;
        this.g = ah9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        qg9 qg9Var = this.c;
        if (qg9Var instanceof ob6) {
            return ((ob6) qg9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ob6.class.getCanonicalName());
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
                recyclerView.z0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        ah9 ah9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.U(view) == this.a) {
                View view2 = this.f;
                ch9 ch9Var = recyclerView.v0;
                g(view2, ah9Var);
                ah9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            ch9 ch9Var2 = recyclerView.v0;
            d(i, i2, ah9Var);
            boolean z = ah9Var.d >= 0;
            ah9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, ah9 ah9Var);

    public abstract void f();

    public abstract void g(View view, ah9 ah9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.v0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            qg9 qg9Var = this.c;
            if (qg9Var.e == this) {
                qg9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
