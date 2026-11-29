// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ta9 {
    public int a = -1;
    public RecyclerView b;
    public ia9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final sa9 g;
    public boolean h;

    public ta9() {
        sa9 sa9Var = new sa9();
        sa9Var.d = -1;
        sa9Var.f = false;
        sa9Var.g = 0;
        sa9Var.a = 0;
        sa9Var.b = 0;
        sa9Var.c = TLObject.FLAG_31;
        sa9Var.e = null;
        this.g = sa9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        ia9 ia9Var = this.c;
        if (ia9Var instanceof v66) {
            return ((v66) ia9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + v66.class.getCanonicalName());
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
                recyclerView.w0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        sa9 sa9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.T(view) == this.a) {
                View view2 = this.f;
                ua9 ua9Var = recyclerView.v0;
                g(view2, sa9Var);
                sa9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            ua9 ua9Var2 = recyclerView.v0;
            d(i, i2, sa9Var);
            boolean z = sa9Var.d >= 0;
            sa9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, sa9 sa9Var);

    public abstract void f();

    public abstract void g(View view, sa9 sa9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.v0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            ia9 ia9Var = this.c;
            if (ia9Var.e == this) {
                ia9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
