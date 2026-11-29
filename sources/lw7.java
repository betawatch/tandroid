// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lw7 extends bt2 {
    public final /* synthetic */ byte d;

    public lw7(v66 v66Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = v66Var;
    }

    @Override // bt2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                ja9 ja9Var = (ja9) view.getLayoutParams();
                x = ia9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin;
                break;
            default:
                ja9 ja9Var2 = (ja9) view.getLayoutParams();
                x = ia9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ja9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // bt2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                ja9 ja9Var = (ja9) view.getLayoutParams();
                Rect rect = ((ja9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin;
                break;
            default:
                ja9 ja9Var2 = (ja9) view.getLayoutParams();
                Rect rect2 = ((ja9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) ja9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ja9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // bt2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                ja9 ja9Var = (ja9) view.getLayoutParams();
                Rect rect = ((ja9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) ja9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ja9Var).bottomMargin;
                break;
            default:
                ja9 ja9Var2 = (ja9) view.getLayoutParams();
                Rect rect2 = ((ja9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) ja9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ja9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // bt2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                ja9 ja9Var = (ja9) view.getLayoutParams();
                w = ia9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin;
                break;
            default:
                ja9 ja9Var2 = (ja9) view.getLayoutParams();
                w = ia9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ja9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // bt2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).m;
            default:
                return ((v66) this.b).n;
        }
    }

    @Override // bt2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                v66 v66Var = (v66) this.b;
                i = v66Var.m;
                D = v66Var.D();
                break;
            default:
                v66 v66Var2 = (v66) this.b;
                i = v66Var2.n;
                D = v66Var2.B();
                break;
        }
        return i - D;
    }

    @Override // bt2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).D();
            default:
                return ((v66) this.b).B();
        }
    }

    @Override // bt2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).k;
            default:
                return ((v66) this.b).l;
        }
    }

    @Override // bt2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).l;
            default:
                return ((v66) this.b).k;
        }
    }

    @Override // bt2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).C();
            default:
                return ((v66) this.b).I();
        }
    }

    @Override // bt2
    public final int k() {
        switch (this.d) {
            case 0:
                v66 v66Var = (v66) this.b;
                return (v66Var.m - v66Var.C()) - v66Var.D();
            default:
                return ((v66) this.b).J();
        }
    }

    @Override // bt2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                v66 v66Var = (v66) this.b;
                Rect rect = (Rect) this.c;
                v66Var.K(view, rect);
                return rect.right;
            default:
                v66 v66Var2 = (v66) this.b;
                Rect rect2 = (Rect) this.c;
                v66Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // bt2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                v66 v66Var = (v66) this.b;
                Rect rect = (Rect) this.c;
                v66Var.K(view, rect);
                return rect.left;
            default:
                v66 v66Var2 = (v66) this.b;
                Rect rect2 = (Rect) this.c;
                v66Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // bt2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((v66) this.b).b;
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
                RecyclerView recyclerView2 = ((v66) this.b).b;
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
