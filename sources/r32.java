// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class r32 extends jc5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r32(hy4 hy4Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = hy4Var;
    }

    @Override // cc6
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((ngb) this.R).M1 != null && wi6.a0;
            default:
                return super.X0();
        }
    }

    @Override // jc5, cc6, ni9
    public final void a0(yj2 yj2Var, zi9 zi9Var) {
        switch (this.Q) {
            case 2:
                super.a0(yj2Var, zi9Var);
                hy4 hy4Var = (hy4) this.R;
                if (hy4Var.V) {
                    hy4Var.V = false;
                    hy4Var.a();
                    break;
                }
                break;
            default:
                super.a0(yj2Var, zi9Var);
                break;
        }
    }

    @Override // cc6, ni9
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).h1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // ni9
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        switch (this.Q) {
            case 0:
                q32 q32Var = new q32(this, recyclerView.getContext());
                q32Var.a = i;
                v0(q32Var);
                break;
            case 1:
                a72 a72Var = new a72(this, recyclerView.getContext());
                a72Var.a = i;
                v0(a72Var);
                break;
            default:
                super.u0(recyclerView, zi9Var, i);
                break;
        }
    }

    @Override // jc5, cc6, ni9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // cc6
    public final void y0(zi9 zi9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.y0(zi9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.Q.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(zi9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r32(i22 i22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = i22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r32(ngb ngbVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = ngbVar;
    }
}
