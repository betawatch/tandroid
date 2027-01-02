// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sx7 extends mr2 {
    public final /* synthetic */ byte d;

    public sx7(h66 h66Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = h66Var;
    }

    @Override // mr2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                l89 l89Var = (l89) view.getLayoutParams();
                x = k89.x(view);
                i = ((ViewGroup.MarginLayoutParams) l89Var).rightMargin;
                break;
            default:
                l89 l89Var2 = (l89) view.getLayoutParams();
                x = k89.v(view);
                i = ((ViewGroup.MarginLayoutParams) l89Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // mr2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                l89 l89Var = (l89) view.getLayoutParams();
                Rect rect = ((l89) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) l89Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) l89Var).rightMargin;
                break;
            default:
                l89 l89Var2 = (l89) view.getLayoutParams();
                Rect rect2 = ((l89) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) l89Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) l89Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // mr2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                l89 l89Var = (l89) view.getLayoutParams();
                Rect rect = ((l89) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) l89Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) l89Var).bottomMargin;
                break;
            default:
                l89 l89Var2 = (l89) view.getLayoutParams();
                Rect rect2 = ((l89) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) l89Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) l89Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // mr2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                l89 l89Var = (l89) view.getLayoutParams();
                w = k89.w(view);
                i = ((ViewGroup.MarginLayoutParams) l89Var).leftMargin;
                break;
            default:
                l89 l89Var2 = (l89) view.getLayoutParams();
                w = k89.y(view);
                i = ((ViewGroup.MarginLayoutParams) l89Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // mr2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((h66) this.b).m;
            default:
                return ((h66) this.b).n;
        }
    }

    @Override // mr2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                h66 h66Var = (h66) this.b;
                i = h66Var.m;
                D = h66Var.D();
                break;
            default:
                h66 h66Var2 = (h66) this.b;
                i = h66Var2.n;
                D = h66Var2.B();
                break;
        }
        return i - D;
    }

    @Override // mr2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((h66) this.b).D();
            default:
                return ((h66) this.b).B();
        }
    }

    @Override // mr2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((h66) this.b).k;
            default:
                return ((h66) this.b).l;
        }
    }

    @Override // mr2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((h66) this.b).l;
            default:
                return ((h66) this.b).k;
        }
    }

    @Override // mr2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((h66) this.b).C();
            default:
                return ((h66) this.b).I();
        }
    }

    @Override // mr2
    public final int k() {
        switch (this.d) {
            case 0:
                h66 h66Var = (h66) this.b;
                return (h66Var.m - h66Var.C()) - h66Var.D();
            default:
                return ((h66) this.b).J();
        }
    }

    @Override // mr2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                h66 h66Var = (h66) this.b;
                Rect rect = (Rect) this.c;
                h66Var.K(view, rect);
                return rect.right;
            default:
                h66 h66Var2 = (h66) this.b;
                Rect rect2 = (Rect) this.c;
                h66Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // mr2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                h66 h66Var = (h66) this.b;
                Rect rect = (Rect) this.c;
                h66Var.K(view, rect);
                return rect.left;
            default:
                h66 h66Var2 = (h66) this.b;
                Rect rect2 = (Rect) this.c;
                h66Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // mr2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((h66) this.b).b;
                if (recyclerView != null) {
                    int K = recyclerView.e.K();
                    while (i2 < K) {
                        recyclerView.e.I(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = ((h66) this.b).b;
                if (recyclerView2 != null) {
                    int K2 = recyclerView2.e.K();
                    while (i2 < K2) {
                        recyclerView2.e.I(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
