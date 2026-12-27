// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o52 extends ph5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o52(b35 b35Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = b35Var;
    }

    @Override // vh6
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((cnb) this.R).P1 != null && oo6.a0;
            default:
                return super.X0();
        }
    }

    @Override // ph5, vh6, bo9
    public final void a0(ul2 ul2Var, no9 no9Var) {
        switch (this.Q) {
            case 2:
                super.a0(ul2Var, no9Var);
                b35 b35Var = (b35) this.R;
                if (b35Var.b0) {
                    b35Var.b0 = false;
                    b35Var.a();
                    break;
                }
                break;
            default:
                super.a0(ul2Var, no9Var);
                break;
        }
    }

    @Override // vh6, bo9
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).k1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // bo9
    public final void u0(RecyclerView recyclerView, no9 no9Var, int i) {
        switch (this.Q) {
            case 0:
                n52 n52Var = new n52(this, recyclerView.getContext());
                n52Var.a = i;
                v0(n52Var);
                break;
            case 1:
                x82 x82Var = new x82(this, recyclerView.getContext());
                x82Var.a = i;
                v0(x82Var);
                break;
            default:
                super.u0(recyclerView, no9Var, i);
                break;
        }
    }

    @Override // ph5, vh6, bo9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // vh6
    public final void y0(no9 no9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.y0(no9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(no9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o52(g42 g42Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = g42Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o52(cnb cnbVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = cnbVar;
    }
}
