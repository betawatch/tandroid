// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d42 extends ah4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ p22 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d42(h62 h62Var, xu xuVar) {
        super(0, 0, xuVar);
        this.U = (byte) 2;
        this.V = h62Var;
    }

    @Override // pe9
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

    @Override // pe9
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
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
                c62 c62Var = new c62(this, recyclerView.getContext());
                c62Var.a = i;
                v0(c62Var);
                break;
            case 3:
                k82 k82Var = new k82(this, recyclerView.getContext());
                k82Var.a = i;
                v0(k82Var);
                break;
            default:
                u82 u82Var = new u82(this, recyclerView.getContext());
                u82Var.a = i;
                v0(u82Var);
                break;
        }
    }

    @Override // l96
    public final void y0(bf9 bf9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(bf9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((h62) this.V).g0.getHeight());
                break;
            default:
                super.y0(bf9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d42(p22 p22Var, int i, ce9 ce9Var, byte b) {
        super(i, 0, ce9Var);
        this.U = b;
        this.V = p22Var;
    }
}
