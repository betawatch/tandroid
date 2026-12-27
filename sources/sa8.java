// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sa8 extends mw2 {
    public final /* synthetic */ byte d;

    public sa8(xh6 xh6Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = xh6Var;
    }

    @Override // mw2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                bp9 bp9Var = (bp9) view.getLayoutParams();
                x = ap9.x(view);
                i = ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin;
                break;
            default:
                bp9 bp9Var2 = (bp9) view.getLayoutParams();
                x = ap9.v(view);
                i = ((ViewGroup.MarginLayoutParams) bp9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // mw2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                bp9 bp9Var = (bp9) view.getLayoutParams();
                Rect rect = ((bp9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin;
                break;
            default:
                bp9 bp9Var2 = (bp9) view.getLayoutParams();
                Rect rect2 = ((bp9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) bp9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) bp9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // mw2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                bp9 bp9Var = (bp9) view.getLayoutParams();
                Rect rect = ((bp9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bp9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) bp9Var).bottomMargin;
                break;
            default:
                bp9 bp9Var2 = (bp9) view.getLayoutParams();
                Rect rect2 = ((bp9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) bp9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) bp9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // mw2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                bp9 bp9Var = (bp9) view.getLayoutParams();
                w = ap9.w(view);
                i = ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin;
                break;
            default:
                bp9 bp9Var2 = (bp9) view.getLayoutParams();
                w = ap9.y(view);
                i = ((ViewGroup.MarginLayoutParams) bp9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // mw2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((xh6) this.b).m;
            default:
                return ((xh6) this.b).n;
        }
    }

    @Override // mw2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                xh6 xh6Var = (xh6) this.b;
                i = xh6Var.m;
                D = xh6Var.D();
                break;
            default:
                xh6 xh6Var2 = (xh6) this.b;
                i = xh6Var2.n;
                D = xh6Var2.B();
                break;
        }
        return i - D;
    }

    @Override // mw2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((xh6) this.b).D();
            default:
                return ((xh6) this.b).B();
        }
    }

    @Override // mw2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((xh6) this.b).k;
            default:
                return ((xh6) this.b).l;
        }
    }

    @Override // mw2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((xh6) this.b).l;
            default:
                return ((xh6) this.b).k;
        }
    }

    @Override // mw2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((xh6) this.b).C();
            default:
                return ((xh6) this.b).I();
        }
    }

    @Override // mw2
    public final int k() {
        switch (this.d) {
            case 0:
                xh6 xh6Var = (xh6) this.b;
                return (xh6Var.m - xh6Var.C()) - xh6Var.D();
            default:
                return ((xh6) this.b).J();
        }
    }

    @Override // mw2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                xh6 xh6Var = (xh6) this.b;
                Rect rect = (Rect) this.c;
                xh6Var.K(view, rect);
                return rect.right;
            default:
                xh6 xh6Var2 = (xh6) this.b;
                Rect rect2 = (Rect) this.c;
                xh6Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // mw2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                xh6 xh6Var = (xh6) this.b;
                Rect rect = (Rect) this.c;
                xh6Var.K(view, rect);
                return rect.left;
            default:
                xh6 xh6Var2 = (xh6) this.b;
                Rect rect2 = (Rect) this.c;
                xh6Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // mw2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((xh6) this.b).b;
                if (recyclerView != null) {
                    int J = recyclerView.e.J();
                    while (i2 < J) {
                        recyclerView.e.H(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = ((xh6) this.b).b;
                if (recyclerView2 != null) {
                    int J2 = recyclerView2.e.J();
                    while (i2 < J2) {
                        recyclerView2.e.H(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
