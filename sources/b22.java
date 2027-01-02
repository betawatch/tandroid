// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b22 extends z85 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b22(tu4 tu4Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = tu4Var;
    }

    @Override // h66
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((i2b) this.R).P1 != null && md6.a0;
            default:
                return super.X0();
        }
    }

    @Override // z85, h66, k89
    public final void a0(bh2 bh2Var, w89 w89Var) {
        switch (this.Q) {
            case 2:
                super.a0(bh2Var, w89Var);
                tu4 tu4Var = (tu4) this.R;
                if (tu4Var.b0) {
                    tu4Var.b0 = false;
                    tu4Var.a();
                    break;
                }
                break;
            default:
                super.a0(bh2Var, w89Var);
                break;
        }
    }

    @Override // h66, k89
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).k1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // k89
    public final void u0(RecyclerView recyclerView, w89 w89Var, int i) {
        switch (this.Q) {
            case 0:
                a22 a22Var = new a22(this, recyclerView.getContext());
                a22Var.a = i;
                v0(a22Var);
                break;
            case 1:
                h52 h52Var = new h52(this, recyclerView.getContext());
                h52Var.a = i;
                v0(h52Var);
                break;
            default:
                super.u0(recyclerView, w89Var, i);
                break;
        }
    }

    @Override // z85, h66, k89
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // h66
    public final void y0(w89 w89Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.y0(w89Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(w89Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b22(t02 t02Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = t02Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b22(i2b i2bVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = i2bVar;
    }
}
