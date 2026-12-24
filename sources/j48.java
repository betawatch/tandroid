// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class j48 extends ju2 {
    public final /* synthetic */ byte d;

    public j48(cc6 cc6Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = cc6Var;
    }

    @Override // ju2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                oi9 oi9Var = (oi9) view.getLayoutParams();
                x = ni9.x(view);
                i = ((ViewGroup.MarginLayoutParams) oi9Var).rightMargin;
                break;
            default:
                oi9 oi9Var2 = (oi9) view.getLayoutParams();
                x = ni9.v(view);
                i = ((ViewGroup.MarginLayoutParams) oi9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // ju2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                oi9 oi9Var = (oi9) view.getLayoutParams();
                Rect rect = ((oi9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) oi9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) oi9Var).rightMargin;
                break;
            default:
                oi9 oi9Var2 = (oi9) view.getLayoutParams();
                Rect rect2 = ((oi9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) oi9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) oi9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // ju2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                oi9 oi9Var = (oi9) view.getLayoutParams();
                Rect rect = ((oi9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) oi9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) oi9Var).bottomMargin;
                break;
            default:
                oi9 oi9Var2 = (oi9) view.getLayoutParams();
                Rect rect2 = ((oi9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) oi9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) oi9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // ju2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                oi9 oi9Var = (oi9) view.getLayoutParams();
                w = ni9.w(view);
                i = ((ViewGroup.MarginLayoutParams) oi9Var).leftMargin;
                break;
            default:
                oi9 oi9Var2 = (oi9) view.getLayoutParams();
                w = ni9.y(view);
                i = ((ViewGroup.MarginLayoutParams) oi9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // ju2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((cc6) this.b).m;
            default:
                return ((cc6) this.b).n;
        }
    }

    @Override // ju2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                cc6 cc6Var = (cc6) this.b;
                i = cc6Var.m;
                D = cc6Var.D();
                break;
            default:
                cc6 cc6Var2 = (cc6) this.b;
                i = cc6Var2.n;
                D = cc6Var2.B();
                break;
        }
        return i - D;
    }

    @Override // ju2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((cc6) this.b).D();
            default:
                return ((cc6) this.b).B();
        }
    }

    @Override // ju2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((cc6) this.b).k;
            default:
                return ((cc6) this.b).l;
        }
    }

    @Override // ju2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((cc6) this.b).l;
            default:
                return ((cc6) this.b).k;
        }
    }

    @Override // ju2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((cc6) this.b).C();
            default:
                return ((cc6) this.b).I();
        }
    }

    @Override // ju2
    public final int k() {
        switch (this.d) {
            case 0:
                cc6 cc6Var = (cc6) this.b;
                return (cc6Var.m - cc6Var.C()) - cc6Var.D();
            default:
                return ((cc6) this.b).J();
        }
    }

    @Override // ju2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                cc6 cc6Var = (cc6) this.b;
                Rect rect = (Rect) this.c;
                cc6Var.K(view, rect);
                return rect.right;
            default:
                cc6 cc6Var2 = (cc6) this.b;
                Rect rect2 = (Rect) this.c;
                cc6Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // ju2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                cc6 cc6Var = (cc6) this.b;
                Rect rect = (Rect) this.c;
                cc6Var.K(view, rect);
                return rect.left;
            default:
                cc6 cc6Var2 = (cc6) this.b;
                Rect rect2 = (Rect) this.c;
                cc6Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // ju2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((cc6) this.b).b;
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
                RecyclerView recyclerView2 = ((cc6) this.b).b;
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
