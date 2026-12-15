// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class js0 extends ac5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(peb pebVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = pebVar;
    }

    @Override // nb6
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((peb) this.R).M1 != null && hi6.a0;
            default:
                return super.X0();
        }
    }

    @Override // ac5, nb6, pg9
    public final void a0(yj2 yj2Var, bh9 bh9Var) {
        switch (this.Q) {
            case 3:
                super.a0(yj2Var, bh9Var);
                ay4 ay4Var = (ay4) this.R;
                if (ay4Var.V) {
                    ay4Var.V = false;
                    ay4Var.a();
                    break;
                }
                break;
            default:
                super.a0(yj2Var, bh9Var);
                break;
        }
    }

    @Override // nb6, pg9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).n1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // ac5, nb6, pg9
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
        switch (this.Q) {
            case 0:
                if (((ps0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, yj2Var, bh9Var);
            default:
                return super.n0(i, yj2Var, bh9Var);
        }
    }

    @Override // pg9
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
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
                super.u0(recyclerView, bh9Var, i);
                break;
        }
    }

    @Override // ac5, nb6, pg9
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

    @Override // nb6
    public final void y0(bh9 bh9Var, int[] iArr) {
        switch (this.Q) {
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (!chatAttachAlertPhotoLayout.D0()) {
                    super.y0(bh9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.Q.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(bh9Var, iArr);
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
