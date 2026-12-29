// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s48 extends yt2 {
    public final /* synthetic */ byte d;

    public s48(xb6 xb6Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = xb6Var;
    }

    @Override // yt2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                oh9 oh9Var = (oh9) view.getLayoutParams();
                x = nh9.x(view);
                i = ((ViewGroup.MarginLayoutParams) oh9Var).rightMargin;
                break;
            default:
                oh9 oh9Var2 = (oh9) view.getLayoutParams();
                x = nh9.v(view);
                i = ((ViewGroup.MarginLayoutParams) oh9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // yt2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                oh9 oh9Var = (oh9) view.getLayoutParams();
                Rect rect = ((oh9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) oh9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) oh9Var).rightMargin;
                break;
            default:
                oh9 oh9Var2 = (oh9) view.getLayoutParams();
                Rect rect2 = ((oh9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) oh9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) oh9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // yt2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                oh9 oh9Var = (oh9) view.getLayoutParams();
                Rect rect = ((oh9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) oh9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) oh9Var).bottomMargin;
                break;
            default:
                oh9 oh9Var2 = (oh9) view.getLayoutParams();
                Rect rect2 = ((oh9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) oh9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) oh9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // yt2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                oh9 oh9Var = (oh9) view.getLayoutParams();
                w = nh9.w(view);
                i = ((ViewGroup.MarginLayoutParams) oh9Var).leftMargin;
                break;
            default:
                oh9 oh9Var2 = (oh9) view.getLayoutParams();
                w = nh9.y(view);
                i = ((ViewGroup.MarginLayoutParams) oh9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // yt2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((xb6) this.b).m;
            default:
                return ((xb6) this.b).n;
        }
    }

    @Override // yt2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                xb6 xb6Var = (xb6) this.b;
                i = xb6Var.m;
                D = xb6Var.D();
                break;
            default:
                xb6 xb6Var2 = (xb6) this.b;
                i = xb6Var2.n;
                D = xb6Var2.B();
                break;
        }
        return i - D;
    }

    @Override // yt2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((xb6) this.b).D();
            default:
                return ((xb6) this.b).B();
        }
    }

    @Override // yt2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((xb6) this.b).k;
            default:
                return ((xb6) this.b).l;
        }
    }

    @Override // yt2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((xb6) this.b).l;
            default:
                return ((xb6) this.b).k;
        }
    }

    @Override // yt2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((xb6) this.b).C();
            default:
                return ((xb6) this.b).I();
        }
    }

    @Override // yt2
    public final int k() {
        switch (this.d) {
            case 0:
                xb6 xb6Var = (xb6) this.b;
                return (xb6Var.m - xb6Var.C()) - xb6Var.D();
            default:
                return ((xb6) this.b).J();
        }
    }

    @Override // yt2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                xb6 xb6Var = (xb6) this.b;
                Rect rect = (Rect) this.c;
                xb6Var.K(view, rect);
                return rect.right;
            default:
                xb6 xb6Var2 = (xb6) this.b;
                Rect rect2 = (Rect) this.c;
                xb6Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // yt2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                xb6 xb6Var = (xb6) this.b;
                Rect rect = (Rect) this.c;
                xb6Var.K(view, rect);
                return rect.left;
            default:
                xb6 xb6Var2 = (xb6) this.b;
                Rect rect2 = (Rect) this.c;
                xb6Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // yt2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((xb6) this.b).b;
                if (recyclerView != null) {
                    int H = recyclerView.e.H();
                    while (i2 < H) {
                        recyclerView.e.G(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = ((xb6) this.b).b;
                if (recyclerView2 != null) {
                    int H2 = recyclerView2.e.H();
                    while (i2 < H2) {
                        recyclerView2.e.G(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
