// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class as0 extends m75 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as0(p7b p7bVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = p7bVar;
    }

    @Override // v66
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((p7b) this.R).Q1 != null && nd6.a0;
            default:
                return super.X0();
        }
    }

    @Override // m75, v66, ia9
    public final void a0(vi2 vi2Var, ua9 ua9Var) {
        switch (this.Q) {
            case 3:
                super.a0(vi2Var, ua9Var);
                cv4 cv4Var = (cv4) this.R;
                if (cv4Var.V) {
                    cv4Var.V = false;
                    cv4Var.a();
                    break;
                }
                break;
            default:
                super.a0(vi2Var, ua9Var);
                break;
        }
    }

    @Override // m75, v66, ia9
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        switch (this.Q) {
            case 0:
                if (((gs0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, vi2Var, ua9Var);
            default:
                return super.n0(i, vi2Var, ua9Var);
        }
    }

    @Override // ia9
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        switch (this.Q) {
            case 1:
                l32 l32Var = new l32(this, recyclerView.getContext());
                l32Var.a = i;
                v0(l32Var);
                break;
            case 2:
                q62 q62Var = new q62(this, recyclerView.getContext());
                q62Var.a = i;
                v0(q62Var);
                break;
            default:
                super.u0(recyclerView, ua9Var, i);
                break;
        }
    }

    @Override // m75, v66, ia9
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
    public /* synthetic */ as0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ as0(g22 g22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = g22Var;
    }
}
