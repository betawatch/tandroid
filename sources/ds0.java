// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ds0 extends ba5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds0(icb icbVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = icbVar;
    }

    @Override // l96
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((icb) this.R).M1 != null && fg6.a0;
            default:
                return super.X0();
        }
    }

    @Override // ba5, l96, pe9
    public final void a0(ij2 ij2Var, bf9 bf9Var) {
        switch (this.Q) {
            case 3:
                super.a0(ij2Var, bf9Var);
                hx4 hx4Var = (hx4) this.R;
                if (hx4Var.V) {
                    hx4Var.V = false;
                    hx4Var.a();
                    break;
                }
                break;
            default:
                super.a0(ij2Var, bf9Var);
                break;
        }
    }

    @Override // l96, pe9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).b1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // ba5, l96, pe9
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        switch (this.Q) {
            case 0:
                if (((js0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, ij2Var, bf9Var);
            default:
                return super.n0(i, ij2Var, bf9Var);
        }
    }

    @Override // pe9
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        switch (this.Q) {
            case 1:
                x32 x32Var = new x32(this, recyclerView.getContext());
                x32Var.a = i;
                v0(x32Var);
                break;
            case 2:
                e72 e72Var = new e72(this, recyclerView.getContext());
                e72Var.a = i;
                v0(e72Var);
                break;
            default:
                super.u0(recyclerView, bf9Var, i);
                break;
        }
    }

    @Override // ba5, l96, pe9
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
    public /* synthetic */ ds0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds0(p22 p22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = p22Var;
    }
}
