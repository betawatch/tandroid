// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l32 extends rf4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ x12 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l32(p52 p52Var, eu euVar) {
        super(0, 0, euVar);
        this.U = (byte) 2;
        this.V = p52Var;
    }

    @Override // jc9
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

    @Override // jc9
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        switch (this.U) {
            case 0:
                k32 k32Var = new k32(this, recyclerView.getContext());
                k32Var.a = i;
                v0(k32Var);
                break;
            case 1:
                e42 e42Var = new e42(this, recyclerView.getContext());
                e42Var.a = i;
                v0(e42Var);
                break;
            case 2:
                k52 k52Var = new k52(this, recyclerView.getContext());
                k52Var.a = i;
                v0(k52Var);
                break;
            case 3:
                s72 s72Var = new s72(this, recyclerView.getContext());
                s72Var.a = i;
                v0(s72Var);
                break;
            default:
                c82 c82Var = new c82(this, recyclerView.getContext());
                c82Var.a = i;
                v0(c82Var);
                break;
        }
    }

    @Override // b86
    public final void y0(vc9 vc9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(vc9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((p52) this.V).g0.getHeight());
                break;
            default:
                super.y0(vc9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l32(x12 x12Var, int i, tb9 tb9Var, byte b) {
        super(i, 0, tb9Var);
        this.U = b;
        this.V = x12Var;
    }
}
