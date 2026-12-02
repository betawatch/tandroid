// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class oy7 extends ys2 {
    public final /* synthetic */ byte d;

    public oy7(a86 a86Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = a86Var;
    }

    @Override // ys2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                lc9 lc9Var = (lc9) view.getLayoutParams();
                x = kc9.x(view);
                i = ((ViewGroup.MarginLayoutParams) lc9Var).rightMargin;
                break;
            default:
                lc9 lc9Var2 = (lc9) view.getLayoutParams();
                x = kc9.v(view);
                i = ((ViewGroup.MarginLayoutParams) lc9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // ys2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                lc9 lc9Var = (lc9) view.getLayoutParams();
                Rect rect = ((lc9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) lc9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) lc9Var).rightMargin;
                break;
            default:
                lc9 lc9Var2 = (lc9) view.getLayoutParams();
                Rect rect2 = ((lc9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) lc9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) lc9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // ys2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                lc9 lc9Var = (lc9) view.getLayoutParams();
                Rect rect = ((lc9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) lc9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) lc9Var).bottomMargin;
                break;
            default:
                lc9 lc9Var2 = (lc9) view.getLayoutParams();
                Rect rect2 = ((lc9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) lc9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) lc9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // ys2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                lc9 lc9Var = (lc9) view.getLayoutParams();
                w = kc9.w(view);
                i = ((ViewGroup.MarginLayoutParams) lc9Var).leftMargin;
                break;
            default:
                lc9 lc9Var2 = (lc9) view.getLayoutParams();
                w = kc9.y(view);
                i = ((ViewGroup.MarginLayoutParams) lc9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // ys2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((a86) this.b).m;
            default:
                return ((a86) this.b).n;
        }
    }

    @Override // ys2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                a86 a86Var = (a86) this.b;
                i = a86Var.m;
                D = a86Var.D();
                break;
            default:
                a86 a86Var2 = (a86) this.b;
                i = a86Var2.n;
                D = a86Var2.B();
                break;
        }
        return i - D;
    }

    @Override // ys2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((a86) this.b).D();
            default:
                return ((a86) this.b).B();
        }
    }

    @Override // ys2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((a86) this.b).k;
            default:
                return ((a86) this.b).l;
        }
    }

    @Override // ys2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((a86) this.b).l;
            default:
                return ((a86) this.b).k;
        }
    }

    @Override // ys2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((a86) this.b).C();
            default:
                return ((a86) this.b).I();
        }
    }

    @Override // ys2
    public final int k() {
        switch (this.d) {
            case 0:
                a86 a86Var = (a86) this.b;
                return (a86Var.m - a86Var.C()) - a86Var.D();
            default:
                return ((a86) this.b).J();
        }
    }

    @Override // ys2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                a86 a86Var = (a86) this.b;
                Rect rect = (Rect) this.c;
                a86Var.K(view, rect);
                return rect.right;
            default:
                a86 a86Var2 = (a86) this.b;
                Rect rect2 = (Rect) this.c;
                a86Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // ys2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                a86 a86Var = (a86) this.b;
                Rect rect = (Rect) this.c;
                a86Var.K(view, rect);
                return rect.left;
            default:
                a86 a86Var2 = (a86) this.b;
                Rect rect2 = (Rect) this.c;
                a86Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // ys2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((a86) this.b).b;
                if (recyclerView != null) {
                    int M = recyclerView.e.M();
                    while (i2 < M) {
                        recyclerView.e.K(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = ((a86) this.b).b;
                if (recyclerView2 != null) {
                    int M2 = recyclerView2.e.M();
                    while (i2 < M2) {
                        recyclerView2.e.K(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
