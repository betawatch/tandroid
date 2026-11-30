// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cw7 extends es2 {
    public final /* synthetic */ byte d;

    public cw7(a66 a66Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = a66Var;
    }

    @Override // es2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                z99 z99Var = (z99) view.getLayoutParams();
                x = y99.x(view);
                i = ((ViewGroup.MarginLayoutParams) z99Var).rightMargin;
                break;
            default:
                z99 z99Var2 = (z99) view.getLayoutParams();
                x = y99.v(view);
                i = ((ViewGroup.MarginLayoutParams) z99Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // es2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                z99 z99Var = (z99) view.getLayoutParams();
                Rect rect = ((z99) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) z99Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) z99Var).rightMargin;
                break;
            default:
                z99 z99Var2 = (z99) view.getLayoutParams();
                Rect rect2 = ((z99) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) z99Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) z99Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // es2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                z99 z99Var = (z99) view.getLayoutParams();
                Rect rect = ((z99) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) z99Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) z99Var).bottomMargin;
                break;
            default:
                z99 z99Var2 = (z99) view.getLayoutParams();
                Rect rect2 = ((z99) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) z99Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) z99Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // es2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                z99 z99Var = (z99) view.getLayoutParams();
                w = y99.w(view);
                i = ((ViewGroup.MarginLayoutParams) z99Var).leftMargin;
                break;
            default:
                z99 z99Var2 = (z99) view.getLayoutParams();
                w = y99.y(view);
                i = ((ViewGroup.MarginLayoutParams) z99Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // es2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).m;
            default:
                return ((a66) this.b).n;
        }
    }

    @Override // es2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                a66 a66Var = (a66) this.b;
                i = a66Var.m;
                D = a66Var.D();
                break;
            default:
                a66 a66Var2 = (a66) this.b;
                i = a66Var2.n;
                D = a66Var2.B();
                break;
        }
        return i - D;
    }

    @Override // es2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).D();
            default:
                return ((a66) this.b).B();
        }
    }

    @Override // es2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).k;
            default:
                return ((a66) this.b).l;
        }
    }

    @Override // es2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).l;
            default:
                return ((a66) this.b).k;
        }
    }

    @Override // es2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).C();
            default:
                return ((a66) this.b).I();
        }
    }

    @Override // es2
    public final int k() {
        switch (this.d) {
            case 0:
                a66 a66Var = (a66) this.b;
                return (a66Var.m - a66Var.C()) - a66Var.D();
            default:
                return ((a66) this.b).J();
        }
    }

    @Override // es2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                a66 a66Var = (a66) this.b;
                Rect rect = (Rect) this.c;
                a66Var.K(view, rect);
                return rect.right;
            default:
                a66 a66Var2 = (a66) this.b;
                Rect rect2 = (Rect) this.c;
                a66Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // es2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                a66 a66Var = (a66) this.b;
                Rect rect = (Rect) this.c;
                a66Var.K(view, rect);
                return rect.left;
            default:
                a66 a66Var2 = (a66) this.b;
                Rect rect2 = (Rect) this.c;
                a66Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // es2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((a66) this.b).b;
                if (recyclerView != null) {
                    int K = recyclerView.e.K();
                    while (i2 < K) {
                        recyclerView.e.J(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = ((a66) this.b).b;
                if (recyclerView2 != null) {
                    int K2 = recyclerView2.e.K();
                    while (i2 < K2) {
                        recyclerView2.e.J(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
