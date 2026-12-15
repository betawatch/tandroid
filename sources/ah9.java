// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ah9 {
    public int a = -1;
    public RecyclerView b;
    public pg9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final zg9 g;
    public boolean h;

    public ah9() {
        zg9 zg9Var = new zg9();
        zg9Var.d = -1;
        zg9Var.f = false;
        zg9Var.g = 0;
        zg9Var.a = 0;
        zg9Var.b = 0;
        zg9Var.c = TLObject.FLAG_31;
        zg9Var.e = null;
        this.g = zg9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        pg9 pg9Var = this.c;
        if (pg9Var instanceof nb6) {
            return ((nb6) pg9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + nb6.class.getCanonicalName());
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
        zg9 zg9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.U(view) == this.a) {
                View view2 = this.f;
                bh9 bh9Var = recyclerView.v0;
                g(view2, zg9Var);
                zg9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            bh9 bh9Var2 = recyclerView.v0;
            d(i, i2, zg9Var);
            boolean z = zg9Var.d >= 0;
            zg9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, zg9 zg9Var);

    public abstract void f();

    public abstract void g(View view, zg9 zg9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.v0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            pg9 pg9Var = this.c;
            if (pg9Var.e == this) {
                pg9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
