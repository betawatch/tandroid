// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v22 extends ve4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ k12 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v22(x42 x42Var, fu fuVar) {
        super(0, 0, fuVar);
        this.U = (byte) 2;
        this.V = x42Var;
    }

    @Override // fb9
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

    @Override // fb9
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        switch (this.U) {
            case 0:
                u22 u22Var = new u22(this, recyclerView.getContext());
                u22Var.a = i;
                v0(u22Var);
                break;
            case 1:
                o32 o32Var = new o32(this, recyclerView.getContext());
                o32Var.a = i;
                v0(o32Var);
                break;
            case 2:
                t42 t42Var = new t42(this, recyclerView.getContext());
                t42Var.a = i;
                v0(t42Var);
                break;
            case 3:
                y62 y62Var = new y62(this, recyclerView.getContext());
                y62Var.a = i;
                v0(y62Var);
                break;
            default:
                i72 i72Var = new i72(this, recyclerView.getContext());
                i72Var.a = i;
                v0(i72Var);
                break;
        }
    }

    @Override // e76
    public final void y0(rb9 rb9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(rb9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((x42) this.V).M.getHeight());
                break;
            default:
                super.y0(rb9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v22(k12 k12Var, int i, ra9 ra9Var, byte b) {
        super(i, 0, ra9Var);
        this.U = b;
        this.V = k12Var;
    }
}
