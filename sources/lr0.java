// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class lr0 extends r85 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr0(u9b u9bVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = u9bVar;
    }

    @Override // a86
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((u9b) this.R).M1 != null && ue6.a0;
            default:
                return super.X0();
        }
    }

    @Override // r85, a86, kc9
    public final void a0(qi2 qi2Var, wc9 wc9Var) {
        switch (this.Q) {
            case 3:
                super.a0(qi2Var, wc9Var);
                yv4 yv4Var = (yv4) this.R;
                if (yv4Var.V) {
                    yv4Var.V = false;
                    yv4Var.a();
                    break;
                }
                break;
            default:
                super.a0(qi2Var, wc9Var);
                break;
        }
    }

    @Override // a86, kc9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).b1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // r85, a86, kc9
    public final int n0(int i, qi2 qi2Var, wc9 wc9Var) {
        switch (this.Q) {
            case 0:
                if (((rr0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, qi2Var, wc9Var);
            default:
                return super.n0(i, qi2Var, wc9Var);
        }
    }

    @Override // kc9
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        switch (this.Q) {
            case 1:
                f32 f32Var = new f32(this, recyclerView.getContext());
                f32Var.a = i;
                v0(f32Var);
                break;
            case 2:
                m62 m62Var = new m62(this, recyclerView.getContext());
                m62Var.a = i;
                v0(m62Var);
                break;
            default:
                super.u0(recyclerView, wc9Var, i);
                break;
        }
    }

    @Override // r85, a86, kc9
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
    public /* synthetic */ lr0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lr0(x12 x12Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = x12Var;
    }
}
