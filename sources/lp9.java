// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class lp9 {
    public int a = -1;
    public RecyclerView b;
    public ap9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final kp9 g;
    public boolean h;

    public lp9() {
        kp9 kp9Var = new kp9();
        kp9Var.d = -1;
        kp9Var.f = false;
        kp9Var.g = 0;
        kp9Var.a = 0;
        kp9Var.b = 0;
        kp9Var.c = TLObject.FLAG_31;
        kp9Var.e = null;
        this.g = kp9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        ap9 ap9Var = this.c;
        if (ap9Var instanceof xh6) {
            return ((xh6) ap9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + xh6.class.getCanonicalName());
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
        kp9 kp9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.V(view) == this.a) {
                View view2 = this.f;
                mp9 mp9Var = recyclerView.y0;
                g(view2, kp9Var);
                kp9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            mp9 mp9Var2 = recyclerView.y0;
            d(i, i2, kp9Var);
            boolean z = kp9Var.d >= 0;
            kp9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.v0.a();
            }
        }
    }

    public abstract void d(int i, int i2, kp9 kp9Var);

    public abstract void f();

    public abstract void g(View view, kp9 kp9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.y0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            ap9 ap9Var = this.c;
            if (ap9Var.e == this) {
                ap9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
