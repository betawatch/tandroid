// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class af9 {
    public int a = -1;
    public RecyclerView b;
    public pe9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final ze9 g;
    public boolean h;

    public af9() {
        ze9 ze9Var = new ze9();
        ze9Var.d = -1;
        ze9Var.f = false;
        ze9Var.g = 0;
        ze9Var.a = 0;
        ze9Var.b = 0;
        ze9Var.c = TLObject.FLAG_31;
        ze9Var.e = null;
        this.g = ze9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        pe9 pe9Var = this.c;
        if (pe9Var instanceof l96) {
            return ((l96) pe9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + l96.class.getCanonicalName());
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
        ze9 ze9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.T(view) == this.a) {
                View view2 = this.f;
                bf9 bf9Var = recyclerView.v0;
                g(view2, ze9Var);
                ze9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            bf9 bf9Var2 = recyclerView.v0;
            d(i, i2, ze9Var);
            boolean z = ze9Var.d >= 0;
            ze9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, ze9 ze9Var);

    public abstract void f();

    public abstract void g(View view, ze9 ze9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.v0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            pe9 pe9Var = this.c;
            if (pe9Var.e == this) {
                pe9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
