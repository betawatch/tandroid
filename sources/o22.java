// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o22 extends va5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o22(nw4 nw4Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = nw4Var;
    }

    @Override // l86
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((l7b) this.R).P1 != null && rf6.a0;
            default:
                return super.X0();
        }
    }

    @Override // va5, l86, cc9
    public final void a0(xh2 xh2Var, oc9 oc9Var) {
        switch (this.Q) {
            case 2:
                super.a0(xh2Var, oc9Var);
                nw4 nw4Var = (nw4) this.R;
                if (nw4Var.b0) {
                    nw4Var.b0 = false;
                    nw4Var.a();
                    break;
                }
                break;
            default:
                super.a0(xh2Var, oc9Var);
                break;
        }
    }

    @Override // l86, cc9
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).k1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // cc9
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        switch (this.Q) {
            case 0:
                n22 n22Var = new n22(this, recyclerView.getContext());
                n22Var.a = i;
                v0(n22Var);
                break;
            case 1:
                u52 u52Var = new u52(this, recyclerView.getContext());
                u52Var.a = i;
                v0(u52Var);
                break;
            default:
                super.u0(recyclerView, oc9Var, i);
                break;
        }
    }

    @Override // va5, l86, cc9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // l86
    public final void y0(oc9 oc9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!chatAttachAlertPhotoLayout.B0()) {
                    super.y0(oc9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(oc9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o22(g12 g12Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = g12Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o22(l7b l7bVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = l7bVar;
    }
}
