// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class is0 extends gb5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is0(fdb fdbVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = fdbVar;
    }

    @Override // ra6
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((fdb) this.R).M1 != null && kh6.a0;
            default:
                return super.X0();
        }
    }

    @Override // gb5, ra6, tf9
    public final void a0(mj2 mj2Var, fg9 fg9Var) {
        switch (this.Q) {
            case 3:
                super.a0(mj2Var, fg9Var);
                mx4 mx4Var = (mx4) this.R;
                if (mx4Var.V) {
                    mx4Var.V = false;
                    mx4Var.a();
                    break;
                }
                break;
            default:
                super.a0(mj2Var, fg9Var);
                break;
        }
    }

    @Override // ra6, tf9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).b1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // gb5, ra6, tf9
    public final int n0(int i, mj2 mj2Var, fg9 fg9Var) {
        switch (this.Q) {
            case 0:
                if (((os0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, mj2Var, fg9Var);
            default:
                return super.n0(i, mj2Var, fg9Var);
        }
    }

    @Override // tf9
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        switch (this.Q) {
            case 1:
                b42 b42Var = new b42(this, recyclerView.getContext());
                b42Var.a = i;
                v0(b42Var);
                break;
            case 2:
                i72 i72Var = new i72(this, recyclerView.getContext());
                i72Var.a = i;
                v0(i72Var);
                break;
            default:
                super.u0(recyclerView, fg9Var, i);
                break;
        }
    }

    @Override // gb5, ra6, tf9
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
    public /* synthetic */ is0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is0(t22 t22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = t22Var;
    }
}
