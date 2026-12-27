// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p52 extends rh5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p52(c35 c35Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = c35Var;
    }

    @Override // xh6
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((bob) this.R).P1 != null && qo6.a0;
            default:
                return super.X0();
        }
    }

    @Override // rh5, xh6, ap9
    public final void a0(vl2 vl2Var, mp9 mp9Var) {
        switch (this.Q) {
            case 2:
                super.a0(vl2Var, mp9Var);
                c35 c35Var = (c35) this.R;
                if (c35Var.b0) {
                    c35Var.b0 = false;
                    c35Var.a();
                    break;
                }
                break;
            default:
                super.a0(vl2Var, mp9Var);
                break;
        }
    }

    @Override // xh6, ap9
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).k1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // ap9
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        switch (this.Q) {
            case 0:
                o52 o52Var = new o52(this, recyclerView.getContext());
                o52Var.a = i;
                v0(o52Var);
                break;
            case 1:
                y82 y82Var = new y82(this, recyclerView.getContext());
                y82Var.a = i;
                v0(y82Var);
                break;
            default:
                super.u0(recyclerView, mp9Var, i);
                break;
        }
    }

    @Override // rh5, xh6, ap9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // xh6
    public final void y0(mp9 mp9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.y0(mp9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(mp9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p52(h42 h42Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = h42Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p52(bob bobVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = bobVar;
    }
}
