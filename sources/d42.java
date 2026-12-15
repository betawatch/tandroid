// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d42 extends qh4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ p22 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d42(i62 i62Var, cv cvVar) {
        super(0, 0, cvVar);
        this.U = (byte) 2;
        this.V = i62Var;
    }

    @Override // mg9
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

    @Override // mg9
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        switch (this.U) {
            case 0:
                c42 c42Var = new c42(this, recyclerView.getContext());
                c42Var.a = i;
                v0(c42Var);
                break;
            case 1:
                w42 w42Var = new w42(this, recyclerView.getContext());
                w42Var.a = i;
                v0(w42Var);
                break;
            case 2:
                d62 d62Var = new d62(this, recyclerView.getContext());
                d62Var.a = i;
                v0(d62Var);
                break;
            case 3:
                l82 l82Var = new l82(this, recyclerView.getContext());
                l82Var.a = i;
                v0(l82Var);
                break;
            default:
                w82 w82Var = new w82(this, recyclerView.getContext());
                w82Var.a = i;
                v0(w82Var);
                break;
        }
    }

    @Override // lb6
    public final void y0(yg9 yg9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(yg9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((i62) this.V).g0.getHeight());
                break;
            default:
                super.y0(yg9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d42(p22 p22Var, int i, ag9 ag9Var, byte b) {
        super(i, 0, ag9Var);
        this.U = b;
        this.V = p22Var;
    }
}
