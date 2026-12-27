// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u52 extends em4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ g42 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u52(z72 z72Var, cw cwVar) {
        super(0, 0, cwVar);
        this.U = (byte) 2;
        this.V = z72Var;
    }

    @Override // bo9
    public final int[] t(View view, Rect rect) {
        switch (this.U) {
            case 3:
                int B = this.n - B();
                int top = (view.getTop() + rect.top) - view.getScrollY();
                int height = rect.height() + top;
                int min = Math.min(0, top);
                int max = Math.max(0, height - B);
                if (min == 0) {
                    min = Math.min(top, max);
                }
                return new int[]{0, min};
            default:
                return super.t(view, rect);
        }
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        switch (this.U) {
            case 0:
                t52 t52Var = new t52(this, recyclerView.getContext());
                t52Var.a = i;
                v0(t52Var);
                break;
            case 1:
                n62 n62Var = new n62(this, recyclerView.getContext());
                n62Var.a = i;
                v0(n62Var);
                break;
            case 2:
                u72 u72Var = new u72(this, recyclerView.getContext());
                u72Var.a = i;
                v0(u72Var);
                break;
            case 3:
                da2 da2Var = new da2(this, recyclerView.getContext());
                da2Var.a = i;
                v0(da2Var);
                break;
            default:
                oa2 oa2Var = new oa2(this, recyclerView.getContext());
                oa2Var.a = i;
                v0(oa2Var);
                break;
        }
    }

    @Override // vh6
    public final void y0(no9 no9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(no9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((z72) this.V).j0.getHeight());
                break;
            default:
                super.y0(no9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u52(g42 g42Var, int i, pn9 pn9Var, byte b) {
        super(i, 0, pn9Var);
        this.U = b;
        this.V = g42Var;
    }
}
