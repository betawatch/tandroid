// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class js0 extends dc5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(seb sebVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = sebVar;
    }

    @Override // qb6
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((seb) this.R).M1 != null && ki6.a0;
            default:
                return super.X0();
        }
    }

    @Override // dc5, qb6, sg9
    public final void a0(yj2 yj2Var, eh9 eh9Var) {
        switch (this.Q) {
            case 3:
                super.a0(yj2Var, eh9Var);
                dy4 dy4Var = (dy4) this.R;
                if (dy4Var.V) {
                    dy4Var.V = false;
                    dy4Var.a();
                    break;
                }
                break;
            default:
                super.a0(yj2Var, eh9Var);
                break;
        }
    }

    @Override // qb6, sg9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).n1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // dc5, qb6, sg9
    public final int n0(int i, yj2 yj2Var, eh9 eh9Var) {
        switch (this.Q) {
            case 0:
                if (((ps0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, yj2Var, eh9Var);
            default:
                return super.n0(i, yj2Var, eh9Var);
        }
    }

    @Override // sg9
    public final void u0(RecyclerView recyclerView, eh9 eh9Var, int i) {
        switch (this.Q) {
            case 1:
                x32 x32Var = new x32(this, recyclerView.getContext());
                x32Var.a = i;
                v0(x32Var);
                break;
            case 2:
                f72 f72Var = new f72(this, recyclerView.getContext());
                f72Var.a = i;
                v0(f72Var);
                break;
            default:
                super.u0(recyclerView, eh9Var, i);
                break;
        }
    }

    @Override // dc5, qb6, sg9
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

    @Override // qb6
    public final void y0(eh9 eh9Var, int[] iArr) {
        switch (this.Q) {
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (!chatAttachAlertPhotoLayout.D0()) {
                    super.y0(eh9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.Q.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(eh9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ js0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ js0(p22 p22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = p22Var;
    }
}
