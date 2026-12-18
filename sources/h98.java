// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h98 extends rv2 {
    public final /* synthetic */ byte d;

    public h98(ug6 ug6Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = ug6Var;
    }

    @Override // rv2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                on9 on9Var = (on9) view.getLayoutParams();
                x = nn9.x(view);
                i = ((ViewGroup.MarginLayoutParams) on9Var).rightMargin;
                break;
            default:
                on9 on9Var2 = (on9) view.getLayoutParams();
                x = nn9.v(view);
                i = ((ViewGroup.MarginLayoutParams) on9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // rv2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                on9 on9Var = (on9) view.getLayoutParams();
                Rect rect = ((on9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) on9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) on9Var).rightMargin;
                break;
            default:
                on9 on9Var2 = (on9) view.getLayoutParams();
                Rect rect2 = ((on9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) on9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) on9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // rv2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                on9 on9Var = (on9) view.getLayoutParams();
                Rect rect = ((on9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) on9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) on9Var).bottomMargin;
                break;
            default:
                on9 on9Var2 = (on9) view.getLayoutParams();
                Rect rect2 = ((on9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) on9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) on9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // rv2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                on9 on9Var = (on9) view.getLayoutParams();
                w = nn9.w(view);
                i = ((ViewGroup.MarginLayoutParams) on9Var).leftMargin;
                break;
            default:
                on9 on9Var2 = (on9) view.getLayoutParams();
                w = nn9.y(view);
                i = ((ViewGroup.MarginLayoutParams) on9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // rv2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((ug6) this.b).m;
            default:
                return ((ug6) this.b).n;
        }
    }

    @Override // rv2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                ug6 ug6Var = (ug6) this.b;
                i = ug6Var.m;
                D = ug6Var.D();
                break;
            default:
                ug6 ug6Var2 = (ug6) this.b;
                i = ug6Var2.n;
                D = ug6Var2.B();
                break;
        }
        return i - D;
    }

    @Override // rv2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((ug6) this.b).D();
            default:
                return ((ug6) this.b).B();
        }
    }

    @Override // rv2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((ug6) this.b).k;
            default:
                return ((ug6) this.b).l;
        }
    }

    @Override // rv2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((ug6) this.b).l;
            default:
                return ((ug6) this.b).k;
        }
    }

    @Override // rv2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((ug6) this.b).C();
            default:
                return ((ug6) this.b).I();
        }
    }

    @Override // rv2
    public final int k() {
        switch (this.d) {
            case 0:
                ug6 ug6Var = (ug6) this.b;
                return (ug6Var.m - ug6Var.C()) - ug6Var.D();
            default:
                return ((ug6) this.b).J();
        }
    }

    @Override // rv2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                ug6 ug6Var = (ug6) this.b;
                Rect rect = (Rect) this.c;
                ug6Var.K(view, rect);
                return rect.right;
            default:
                ug6 ug6Var2 = (ug6) this.b;
                Rect rect2 = (Rect) this.c;
                ug6Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // rv2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                ug6 ug6Var = (ug6) this.b;
                Rect rect = (Rect) this.c;
                ug6Var.K(view, rect);
                return rect.left;
            default:
                ug6 ug6Var2 = (ug6) this.b;
                Rect rect2 = (Rect) this.c;
                ug6Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // rv2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((ug6) this.b).b;
                if (recyclerView != null) {
                    int M = recyclerView.e.M();
                    while (i2 < M) {
                        recyclerView.e.L(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = ((ug6) this.b).b;
                if (recyclerView2 != null) {
                    int M2 = recyclerView2.e.M();
                    while (i2 < M2) {
                        recyclerView2.e.L(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
