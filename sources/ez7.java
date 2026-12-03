// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ez7 extends rt2 {
    public final /* synthetic */ byte d;

    public ez7(w86 w86Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = w86Var;
    }

    @Override // rt2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                bd9 bd9Var = (bd9) view.getLayoutParams();
                x = ad9.x(view);
                i = ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin;
                break;
            default:
                bd9 bd9Var2 = (bd9) view.getLayoutParams();
                x = ad9.v(view);
                i = ((ViewGroup.MarginLayoutParams) bd9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // rt2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                bd9 bd9Var = (bd9) view.getLayoutParams();
                Rect rect = ((bd9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin;
                break;
            default:
                bd9 bd9Var2 = (bd9) view.getLayoutParams();
                Rect rect2 = ((bd9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) bd9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) bd9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // rt2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                bd9 bd9Var = (bd9) view.getLayoutParams();
                Rect rect = ((bd9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bd9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) bd9Var).bottomMargin;
                break;
            default:
                bd9 bd9Var2 = (bd9) view.getLayoutParams();
                Rect rect2 = ((bd9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) bd9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) bd9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // rt2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                bd9 bd9Var = (bd9) view.getLayoutParams();
                w = ad9.w(view);
                i = ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin;
                break;
            default:
                bd9 bd9Var2 = (bd9) view.getLayoutParams();
                w = ad9.y(view);
                i = ((ViewGroup.MarginLayoutParams) bd9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // rt2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((w86) this.b).m;
            default:
                return ((w86) this.b).n;
        }
    }

    @Override // rt2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                w86 w86Var = (w86) this.b;
                i = w86Var.m;
                D = w86Var.D();
                break;
            default:
                w86 w86Var2 = (w86) this.b;
                i = w86Var2.n;
                D = w86Var2.B();
                break;
        }
        return i - D;
    }

    @Override // rt2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((w86) this.b).D();
            default:
                return ((w86) this.b).B();
        }
    }

    @Override // rt2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((w86) this.b).k;
            default:
                return ((w86) this.b).l;
        }
    }

    @Override // rt2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((w86) this.b).l;
            default:
                return ((w86) this.b).k;
        }
    }

    @Override // rt2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((w86) this.b).C();
            default:
                return ((w86) this.b).I();
        }
    }

    @Override // rt2
    public final int k() {
        switch (this.d) {
            case 0:
                w86 w86Var = (w86) this.b;
                return (w86Var.m - w86Var.C()) - w86Var.D();
            default:
                return ((w86) this.b).J();
        }
    }

    @Override // rt2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                w86 w86Var = (w86) this.b;
                Rect rect = (Rect) this.c;
                w86Var.K(view, rect);
                return rect.right;
            default:
                w86 w86Var2 = (w86) this.b;
                Rect rect2 = (Rect) this.c;
                w86Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // rt2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                w86 w86Var = (w86) this.b;
                Rect rect = (Rect) this.c;
                w86Var.K(view, rect);
                return rect.left;
            default:
                w86 w86Var2 = (w86) this.b;
                Rect rect2 = (Rect) this.c;
                w86Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // rt2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((w86) this.b).b;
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
                RecyclerView recyclerView2 = ((w86) this.b).b;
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
