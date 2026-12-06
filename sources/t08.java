// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class t08 extends vt2 {
    public final /* synthetic */ byte d;

    public t08(l96 l96Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = l96Var;
    }

    @Override // vt2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                qe9 qe9Var = (qe9) view.getLayoutParams();
                x = pe9.x(view);
                i = ((ViewGroup.MarginLayoutParams) qe9Var).rightMargin;
                break;
            default:
                qe9 qe9Var2 = (qe9) view.getLayoutParams();
                x = pe9.v(view);
                i = ((ViewGroup.MarginLayoutParams) qe9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // vt2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                qe9 qe9Var = (qe9) view.getLayoutParams();
                Rect rect = ((qe9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) qe9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) qe9Var).rightMargin;
                break;
            default:
                qe9 qe9Var2 = (qe9) view.getLayoutParams();
                Rect rect2 = ((qe9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) qe9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) qe9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // vt2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                qe9 qe9Var = (qe9) view.getLayoutParams();
                Rect rect = ((qe9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) qe9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) qe9Var).bottomMargin;
                break;
            default:
                qe9 qe9Var2 = (qe9) view.getLayoutParams();
                Rect rect2 = ((qe9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) qe9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) qe9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // vt2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                qe9 qe9Var = (qe9) view.getLayoutParams();
                w = pe9.w(view);
                i = ((ViewGroup.MarginLayoutParams) qe9Var).leftMargin;
                break;
            default:
                qe9 qe9Var2 = (qe9) view.getLayoutParams();
                w = pe9.y(view);
                i = ((ViewGroup.MarginLayoutParams) qe9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // vt2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((l96) this.b).m;
            default:
                return ((l96) this.b).n;
        }
    }

    @Override // vt2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                l96 l96Var = (l96) this.b;
                i = l96Var.m;
                D = l96Var.D();
                break;
            default:
                l96 l96Var2 = (l96) this.b;
                i = l96Var2.n;
                D = l96Var2.B();
                break;
        }
        return i - D;
    }

    @Override // vt2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((l96) this.b).D();
            default:
                return ((l96) this.b).B();
        }
    }

    @Override // vt2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((l96) this.b).k;
            default:
                return ((l96) this.b).l;
        }
    }

    @Override // vt2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((l96) this.b).l;
            default:
                return ((l96) this.b).k;
        }
    }

    @Override // vt2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((l96) this.b).C();
            default:
                return ((l96) this.b).I();
        }
    }

    @Override // vt2
    public final int k() {
        switch (this.d) {
            case 0:
                l96 l96Var = (l96) this.b;
                return (l96Var.m - l96Var.C()) - l96Var.D();
            default:
                return ((l96) this.b).J();
        }
    }

    @Override // vt2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                l96 l96Var = (l96) this.b;
                Rect rect = (Rect) this.c;
                l96Var.K(view, rect);
                return rect.right;
            default:
                l96 l96Var2 = (l96) this.b;
                Rect rect2 = (Rect) this.c;
                l96Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // vt2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                l96 l96Var = (l96) this.b;
                Rect rect = (Rect) this.c;
                l96Var.K(view, rect);
                return rect.left;
            default:
                l96 l96Var2 = (l96) this.b;
                Rect rect2 = (Rect) this.c;
                l96Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // vt2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((l96) this.b).b;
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
                RecyclerView recyclerView2 = ((l96) this.b).b;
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
