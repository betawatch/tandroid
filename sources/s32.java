// default package

import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s32 extends pd5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(dz4 dz4Var) {
        super(3);
        this.Q = (byte) 2;
        this.R = dz4Var;
    }

    @Override // xb6
    public final boolean X0() {
        switch (this.Q) {
            case 3:
                return ((meb) this.R).P1 != null && fj6.a0;
            default:
                return super.X0();
        }
    }

    @Override // pd5, xb6, nh9
    public final void a0(jj2 jj2Var, zh9 zh9Var) {
        switch (this.Q) {
            case 2:
                super.a0(jj2Var, zh9Var);
                dz4 dz4Var = (dz4) this.R;
                if (dz4Var.b0) {
                    dz4Var.b0 = false;
                    dz4Var.a();
                    break;
                }
                break;
            default:
                super.a0(jj2Var, zh9Var);
                break;
        }
    }

    @Override // xb6, nh9
    public final boolean e() {
        switch (this.Q) {
            case 1:
                return !((ChatAttachAlertPhotoLayout) this.R).k1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // nh9
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        switch (this.Q) {
            case 0:
                r32 r32Var = new r32(this, recyclerView.getContext());
                r32Var.a = i;
                v0(r32Var);
                break;
            case 1:
                z62 z62Var = new z62(this, recyclerView.getContext());
                z62Var.a = i;
                v0(z62Var);
                break;
            default:
                super.u0(recyclerView, zh9Var, i);
                break;
        }
    }

    @Override // pd5, xb6, nh9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
                return false;
            default:
                return super.x0();
        }
    }

    @Override // xb6
    public final void y0(zh9 zh9Var, int[] iArr) {
        switch (this.Q) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.R;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.y0(zh9Var, iArr);
                    break;
                } else {
                    int height = chatAttachAlertPhotoLayout.T.getHeight() / 4;
                    iArr[1] = height;
                    iArr[0] = height;
                    break;
                }
            default:
                super.y0(zh9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s32(k22 k22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = k22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(meb mebVar) {
        super(5);
        this.Q = (byte) 3;
        this.R = mebVar;
    }
}
