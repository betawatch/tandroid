// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class js0 extends yb5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(meb mebVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = mebVar;
    }

    @Override // lb6
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((meb) this.R).M1 != null && fi6.a0;
            default:
                return super.X0();
        }
    }

    @Override // yb5, lb6, mg9
    public final void a0(yj2 yj2Var, yg9 yg9Var) {
        switch (this.Q) {
            case 3:
                super.a0(yj2Var, yg9Var);
                yx4 yx4Var = (yx4) this.R;
                if (yx4Var.V) {
                    yx4Var.V = false;
                    yx4Var.a();
                    break;
                }
                break;
            default:
                super.a0(yj2Var, yg9Var);
                break;
        }
    }

    @Override // lb6, mg9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).n1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // yb5, lb6, mg9
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
        switch (this.Q) {
            case 0:
                if (((ps0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, yj2Var, yg9Var);
            default:
                return super.n0(i, yj2Var, yg9Var);
        }
    }

    @Override // mg9
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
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
                super.u0(recyclerView, yg9Var, i);
                break;
        }
    }

    @Override // yb5, lb6, mg9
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

    @Override // lb6
    public final void y0(yg9 yg9Var, int[] iArr) {
        switch (this.Q) {
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (!chatAttachAlertPhotoLayout.D0()) {
                    super.y0(yg9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.Q.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(yg9Var, iArr);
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
