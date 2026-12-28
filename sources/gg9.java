// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class gg9 {
    public int a = -1;
    public RecyclerView b;
    public vf9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final fg9 g;
    public boolean h;

    public gg9() {
        fg9 fg9Var = new fg9();
        fg9Var.d = -1;
        fg9Var.f = false;
        fg9Var.g = 0;
        fg9Var.a = 0;
        fg9Var.b = 0;
        fg9Var.c = TLObject.FLAG_31;
        fg9Var.e = null;
        this.g = fg9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        vf9 vf9Var = this.c;
        if (vf9Var instanceof tb6) {
            return ((tb6) vf9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + tb6.class.getCanonicalName());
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
        fg9 fg9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.V(view) == this.a) {
                View view2 = this.f;
                hg9 hg9Var = recyclerView.y0;
                g(view2, fg9Var);
                fg9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            hg9 hg9Var2 = recyclerView.y0;
            d(i, i2, fg9Var);
            boolean z = fg9Var.d >= 0;
            fg9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.v0.a();
            }
        }
    }

    public abstract void d(int i, int i2, fg9 fg9Var);

    public abstract void f();

    public abstract void g(View view, fg9 fg9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.y0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            vf9 vf9Var = this.c;
            if (vf9Var.e == this) {
                vf9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
