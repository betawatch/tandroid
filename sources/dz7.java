// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dz7 extends qt2 {
    public final /* synthetic */ byte d;

    public dz7(u86 u86Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = u86Var;
    }

    @Override // qt2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                ad9 ad9Var = (ad9) view.getLayoutParams();
                x = zc9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ad9Var).rightMargin;
                break;
            default:
                ad9 ad9Var2 = (ad9) view.getLayoutParams();
                x = zc9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ad9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // qt2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                ad9 ad9Var = (ad9) view.getLayoutParams();
                Rect rect = ((ad9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) ad9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ad9Var).rightMargin;
                break;
            default:
                ad9 ad9Var2 = (ad9) view.getLayoutParams();
                Rect rect2 = ((ad9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) ad9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ad9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // qt2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                ad9 ad9Var = (ad9) view.getLayoutParams();
                Rect rect = ((ad9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) ad9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ad9Var).bottomMargin;
                break;
            default:
                ad9 ad9Var2 = (ad9) view.getLayoutParams();
                Rect rect2 = ((ad9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) ad9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ad9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // qt2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                ad9 ad9Var = (ad9) view.getLayoutParams();
                w = zc9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ad9Var).leftMargin;
                break;
            default:
                ad9 ad9Var2 = (ad9) view.getLayoutParams();
                w = zc9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ad9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // qt2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).m;
            default:
                return ((u86) this.b).n;
        }
    }

    @Override // qt2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                u86 u86Var = (u86) this.b;
                i = u86Var.m;
                D = u86Var.D();
                break;
            default:
                u86 u86Var2 = (u86) this.b;
                i = u86Var2.n;
                D = u86Var2.B();
                break;
        }
        return i - D;
    }

    @Override // qt2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).D();
            default:
                return ((u86) this.b).B();
        }
    }

    @Override // qt2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).k;
            default:
                return ((u86) this.b).l;
        }
    }

    @Override // qt2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).l;
            default:
                return ((u86) this.b).k;
        }
    }

    @Override // qt2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).C();
            default:
                return ((u86) this.b).I();
        }
    }

    @Override // qt2
    public final int k() {
        switch (this.d) {
            case 0:
                u86 u86Var = (u86) this.b;
                return (u86Var.m - u86Var.C()) - u86Var.D();
            default:
                return ((u86) this.b).J();
        }
    }

    @Override // qt2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                u86 u86Var = (u86) this.b;
                Rect rect = (Rect) this.c;
                u86Var.K(view, rect);
                return rect.right;
            default:
                u86 u86Var2 = (u86) this.b;
                Rect rect2 = (Rect) this.c;
                u86Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // qt2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                u86 u86Var = (u86) this.b;
                Rect rect = (Rect) this.c;
                u86Var.K(view, rect);
                return rect.left;
            default:
                u86 u86Var2 = (u86) this.b;
                Rect rect2 = (Rect) this.c;
                u86Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // qt2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((u86) this.b).b;
                if (recyclerView != null) {
                    int L = recyclerView.e.L();
                    while (i2 < L) {
                        recyclerView.e.K(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = ((u86) this.b).b;
                if (recyclerView2 != null) {
                    int L2 = recyclerView2.e.L();
                    while (i2 < L2) {
                        recyclerView2.e.K(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
