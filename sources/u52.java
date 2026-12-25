// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u52 extends wh5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u52(g35 g35Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = g35Var;
    }

    @Override // bi6
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((jnb) this.R).P1 != null && uo6.a0;
            default:
                return super.X0();
        }
    }

    @Override // wh5, bi6, go9
    public final void a0(cm2 cm2Var, so9 so9Var) {
        switch (this.Q) {
            case 2:
                super.a0(cm2Var, so9Var);
                g35 g35Var = (g35) this.R;
                if (g35Var.b0) {
                    g35Var.b0 = false;
                    g35Var.a();
                    break;
                }
                break;
            default:
                super.a0(cm2Var, so9Var);
                break;
        }
    }

    @Override // bi6, go9
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).k1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // go9
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        switch (this.Q) {
            case 0:
                t52 t52Var = new t52(this, recyclerView.getContext());
                t52Var.a = i;
                v0(t52Var);
                break;
            case 1:
                d92 d92Var = new d92(this, recyclerView.getContext());
                d92Var.a = i;
                v0(d92Var);
                break;
            default:
                super.u0(recyclerView, so9Var, i);
                break;
        }
    }

    @Override // wh5, bi6, go9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // bi6
    public final void y0(so9 so9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.y0(so9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(so9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u52(m42 m42Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = m42Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u52(jnb jnbVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = jnbVar;
    }
}
