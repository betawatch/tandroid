// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ar0 extends u75 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar0(p8b p8bVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = p8bVar;
    }

    @Override // e76
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((p8b) this.R).Q1 != null && xd6.a0;
            default:
                return super.X0();
        }
    }

    @Override // u75, e76, fb9
    public final void a0(xh2 xh2Var, rb9 rb9Var) {
        switch (this.Q) {
            case 3:
                super.a0(xh2Var, rb9Var);
                cv4 cv4Var = (cv4) this.R;
                if (cv4Var.V) {
                    cv4Var.V = false;
                    cv4Var.a();
                    break;
                }
                break;
            default:
                super.a0(xh2Var, rb9Var);
                break;
        }
    }

    @Override // u75, e76, fb9
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        switch (this.Q) {
            case 0:
                if (((gr0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, xh2Var, rb9Var);
            default:
                return super.n0(i, xh2Var, rb9Var);
        }
    }

    @Override // fb9
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        switch (this.Q) {
            case 1:
                p22 p22Var = new p22(this, recyclerView.getContext());
                p22Var.a = i;
                v0(p22Var);
                break;
            case 2:
                u52 u52Var = new u52(this, recyclerView.getContext());
                u52Var.a = i;
                v0(u52Var);
                break;
            default:
                super.u0(recyclerView, rb9Var, i);
                break;
        }
    }

    @Override // u75, e76, fb9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
            case 2:
                return false;
            default:
                return super.x0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar0(k12 k12Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = k12Var;
    }
}
