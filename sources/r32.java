// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r32 extends nd5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r32(cz4 cz4Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = cz4Var;
    }

    @Override // tb6
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((tcb) this.R).P1 != null && ki6.a0;
            default:
                return super.X0();
        }
    }

    @Override // nd5, tb6, vf9
    public final void a0(ij2 ij2Var, hg9 hg9Var) {
        switch (this.Q) {
            case 2:
                super.a0(ij2Var, hg9Var);
                cz4 cz4Var = (cz4) this.R;
                if (cz4Var.b0) {
                    cz4Var.b0 = false;
                    cz4Var.a();
                    break;
                }
                break;
            default:
                super.a0(ij2Var, hg9Var);
                break;
        }
    }

    @Override // tb6, vf9
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).k1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // vf9
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        switch (this.Q) {
            case 0:
                q32 q32Var = new q32(this, recyclerView.getContext());
                q32Var.a = i;
                v0(q32Var);
                break;
            case 1:
                y62 y62Var = new y62(this, recyclerView.getContext());
                y62Var.a = i;
                v0(y62Var);
                break;
            default:
                super.u0(recyclerView, hg9Var, i);
                break;
        }
    }

    @Override // nd5, tb6, vf9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // tb6
    public final void y0(hg9 hg9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.y0(hg9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(hg9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r32(j22 j22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = j22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r32(tcb tcbVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = tcbVar;
    }
}
