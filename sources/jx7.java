// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jx7 extends fs2 {
    public final /* synthetic */ byte d;

    public jx7(e76 e76Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = e76Var;
    }

    @Override // fs2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                gb9 gb9Var = (gb9) view.getLayoutParams();
                x = fb9.x(view);
                i = ((ViewGroup.MarginLayoutParams) gb9Var).rightMargin;
                break;
            default:
                gb9 gb9Var2 = (gb9) view.getLayoutParams();
                x = fb9.v(view);
                i = ((ViewGroup.MarginLayoutParams) gb9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // fs2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                gb9 gb9Var = (gb9) view.getLayoutParams();
                Rect rect = ((gb9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) gb9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) gb9Var).rightMargin;
                break;
            default:
                gb9 gb9Var2 = (gb9) view.getLayoutParams();
                Rect rect2 = ((gb9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) gb9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) gb9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // fs2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                gb9 gb9Var = (gb9) view.getLayoutParams();
                Rect rect = ((gb9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) gb9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) gb9Var).bottomMargin;
                break;
            default:
                gb9 gb9Var2 = (gb9) view.getLayoutParams();
                Rect rect2 = ((gb9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) gb9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) gb9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // fs2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                gb9 gb9Var = (gb9) view.getLayoutParams();
                w = fb9.w(view);
                i = ((ViewGroup.MarginLayoutParams) gb9Var).leftMargin;
                break;
            default:
                gb9 gb9Var2 = (gb9) view.getLayoutParams();
                w = fb9.y(view);
                i = ((ViewGroup.MarginLayoutParams) gb9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // fs2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).m;
            default:
                return ((e76) this.b).n;
        }
    }

    @Override // fs2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                e76 e76Var = (e76) this.b;
                i = e76Var.m;
                D = e76Var.D();
                break;
            default:
                e76 e76Var2 = (e76) this.b;
                i = e76Var2.n;
                D = e76Var2.B();
                break;
        }
        return i - D;
    }

    @Override // fs2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).D();
            default:
                return ((e76) this.b).B();
        }
    }

    @Override // fs2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).k;
            default:
                return ((e76) this.b).l;
        }
    }

    @Override // fs2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).l;
            default:
                return ((e76) this.b).k;
        }
    }

    @Override // fs2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).C();
            default:
                return ((e76) this.b).I();
        }
    }

    @Override // fs2
    public final int k() {
        switch (this.d) {
            case 0:
                e76 e76Var = (e76) this.b;
                return (e76Var.m - e76Var.C()) - e76Var.D();
            default:
                return ((e76) this.b).J();
        }
    }

    @Override // fs2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                e76 e76Var = (e76) this.b;
                Rect rect = (Rect) this.c;
                e76Var.K(view, rect);
                return rect.right;
            default:
                e76 e76Var2 = (e76) this.b;
                Rect rect2 = (Rect) this.c;
                e76Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // fs2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                e76 e76Var = (e76) this.b;
                Rect rect = (Rect) this.c;
                e76Var.K(view, rect);
                return rect.left;
            default:
                e76 e76Var2 = (e76) this.b;
                Rect rect2 = (Rect) this.c;
                e76Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // fs2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((e76) this.b).b;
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
                RecyclerView recyclerView2 = ((e76) this.b).b;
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
