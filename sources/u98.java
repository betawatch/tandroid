// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u98 extends lw2 {
    public final /* synthetic */ byte d;

    public u98(vh6 vh6Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = vh6Var;
    }

    @Override // lw2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                co9 co9Var = (co9) view.getLayoutParams();
                x = bo9.x(view);
                i = ((ViewGroup.MarginLayoutParams) co9Var).rightMargin;
                break;
            default:
                co9 co9Var2 = (co9) view.getLayoutParams();
                x = bo9.v(view);
                i = ((ViewGroup.MarginLayoutParams) co9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // lw2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                co9 co9Var = (co9) view.getLayoutParams();
                Rect rect = ((co9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) co9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) co9Var).rightMargin;
                break;
            default:
                co9 co9Var2 = (co9) view.getLayoutParams();
                Rect rect2 = ((co9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) co9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) co9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // lw2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                co9 co9Var = (co9) view.getLayoutParams();
                Rect rect = ((co9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) co9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) co9Var).bottomMargin;
                break;
            default:
                co9 co9Var2 = (co9) view.getLayoutParams();
                Rect rect2 = ((co9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) co9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) co9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // lw2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                co9 co9Var = (co9) view.getLayoutParams();
                w = bo9.w(view);
                i = ((ViewGroup.MarginLayoutParams) co9Var).leftMargin;
                break;
            default:
                co9 co9Var2 = (co9) view.getLayoutParams();
                w = bo9.y(view);
                i = ((ViewGroup.MarginLayoutParams) co9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // lw2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((vh6) this.b).m;
            default:
                return ((vh6) this.b).n;
        }
    }

    @Override // lw2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                vh6 vh6Var = (vh6) this.b;
                i = vh6Var.m;
                D = vh6Var.D();
                break;
            default:
                vh6 vh6Var2 = (vh6) this.b;
                i = vh6Var2.n;
                D = vh6Var2.B();
                break;
        }
        return i - D;
    }

    @Override // lw2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((vh6) this.b).D();
            default:
                return ((vh6) this.b).B();
        }
    }

    @Override // lw2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((vh6) this.b).k;
            default:
                return ((vh6) this.b).l;
        }
    }

    @Override // lw2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((vh6) this.b).l;
            default:
                return ((vh6) this.b).k;
        }
    }

    @Override // lw2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((vh6) this.b).C();
            default:
                return ((vh6) this.b).I();
        }
    }

    @Override // lw2
    public final int k() {
        switch (this.d) {
            case 0:
                vh6 vh6Var = (vh6) this.b;
                return (vh6Var.m - vh6Var.C()) - vh6Var.D();
            default:
                return ((vh6) this.b).J();
        }
    }

    @Override // lw2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                vh6 vh6Var = (vh6) this.b;
                Rect rect = (Rect) this.c;
                vh6Var.K(view, rect);
                return rect.right;
            default:
                vh6 vh6Var2 = (vh6) this.b;
                Rect rect2 = (Rect) this.c;
                vh6Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // lw2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                vh6 vh6Var = (vh6) this.b;
                Rect rect = (Rect) this.c;
                vh6Var.K(view, rect);
                return rect.left;
            default:
                vh6 vh6Var2 = (vh6) this.b;
                Rect rect2 = (Rect) this.c;
                vh6Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // lw2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((vh6) this.b).b;
                if (recyclerView != null) {
                    int J = recyclerView.e.J();
                    while (i2 < J) {
                        recyclerView.e.H(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = ((vh6) this.b).b;
                if (recyclerView2 != null) {
                    int J2 = recyclerView2.e.J();
                    while (i2 < J2) {
                        recyclerView2.e.H(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
