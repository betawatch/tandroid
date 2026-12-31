// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u22 extends jg4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ g12 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u22(x42 x42Var, pv pvVar) {
        super(0, 0, pvVar);
        this.U = (byte) 2;
        this.V = x42Var;
    }

    @Override // cc9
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

    @Override // cc9
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        switch (this.U) {
            case 0:
                t22 t22Var = new t22(this, recyclerView.getContext());
                t22Var.a = i;
                v0(t22Var);
                break;
            case 1:
                n32 n32Var = new n32(this, recyclerView.getContext());
                n32Var.a = i;
                v0(n32Var);
                break;
            case 2:
                s42 s42Var = new s42(this, recyclerView.getContext());
                s42Var.a = i;
                v0(s42Var);
                break;
            case 3:
                z62 z62Var = new z62(this, recyclerView.getContext());
                z62Var.a = i;
                v0(z62Var);
                break;
            default:
                j72 j72Var = new j72(this, recyclerView.getContext());
                j72Var.a = i;
                v0(j72Var);
                break;
        }
    }

    @Override // l86
    public final void y0(oc9 oc9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(oc9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((x42) this.V).j0.getHeight());
                break;
            default:
                super.y0(oc9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u22(g12 g12Var, int i, rb9 rb9Var, byte b) {
        super(i, 0, rb9Var);
        this.U = b;
        this.V = g12Var;
    }
}
