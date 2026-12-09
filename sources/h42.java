// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h42 extends eh4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ t22 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h42(l62 l62Var, cv cvVar) {
        super(0, 0, cvVar);
        this.U = (byte) 2;
        this.V = l62Var;
    }

    @Override // tf9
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

    @Override // tf9
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        switch (this.U) {
            case 0:
                g42 g42Var = new g42(this, recyclerView.getContext());
                g42Var.a = i;
                v0(g42Var);
                break;
            case 1:
                a52 a52Var = new a52(this, recyclerView.getContext());
                a52Var.a = i;
                v0(a52Var);
                break;
            case 2:
                g62 g62Var = new g62(this, recyclerView.getContext());
                g62Var.a = i;
                v0(g62Var);
                break;
            case 3:
                o82 o82Var = new o82(this, recyclerView.getContext());
                o82Var.a = i;
                v0(o82Var);
                break;
            default:
                y82 y82Var = new y82(this, recyclerView.getContext());
                y82Var.a = i;
                v0(y82Var);
                break;
        }
    }

    @Override // ra6
    public final void y0(fg9 fg9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(fg9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((l62) this.V).g0.getHeight());
                break;
            default:
                super.y0(fg9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h42(t22 t22Var, int i, hf9 hf9Var, byte b) {
        super(i, 0, hf9Var);
        this.U = b;
        this.V = t22Var;
    }
}
