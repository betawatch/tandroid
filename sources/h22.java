// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h22 extends qe4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ t02 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h22(k42 k42Var, pv pvVar) {
        super(0, 0, pvVar);
        this.U = (byte) 2;
        this.V = k42Var;
    }

    @Override // k89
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

    @Override // k89
    public final void u0(RecyclerView recyclerView, w89 w89Var, int i) {
        switch (this.U) {
            case 0:
                g22 g22Var = new g22(this, recyclerView.getContext());
                g22Var.a = i;
                v0(g22Var);
                break;
            case 1:
                a32 a32Var = new a32(this, recyclerView.getContext());
                a32Var.a = i;
                v0(a32Var);
                break;
            case 2:
                f42 f42Var = new f42(this, recyclerView.getContext());
                f42Var.a = i;
                v0(f42Var);
                break;
            case 3:
                k62 k62Var = new k62(this, recyclerView.getContext());
                k62Var.a = i;
                v0(k62Var);
                break;
            default:
                t62 t62Var = new t62(this, recyclerView.getContext());
                t62Var.a = i;
                v0(t62Var);
                break;
        }
    }

    @Override // h66
    public final void y0(w89 w89Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(w89Var, iArr);
                iArr[1] = Math.max(iArr[1], ((k42) this.V).j0.getHeight());
                break;
            default:
                super.y0(w89Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h22(t02 t02Var, int i, a89 a89Var, byte b) {
        super(i, 0, a89Var);
        this.U = b;
        this.V = t02Var;
    }
}
