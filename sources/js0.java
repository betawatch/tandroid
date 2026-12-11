// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class js0 extends gb5 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(adb adbVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = adbVar;
    }

    @Override // pa6
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((adb) this.R).M1 != null && jh6.a0;
            default:
                return super.X0();
        }
    }

    @Override // gb5, pa6, kf9
    public final void a0(mj2 mj2Var, wf9 wf9Var) {
        switch (this.Q) {
            case 3:
                super.a0(mj2Var, wf9Var);
                kx4 kx4Var = (kx4) this.R;
                if (kx4Var.V) {
                    kx4Var.V = false;
                    kx4Var.a();
                    break;
                }
                break;
            default:
                super.a0(mj2Var, wf9Var);
                break;
        }
    }

    @Override // pa6, kf9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).b1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // gb5, pa6, kf9
    public final int n0(int i, mj2 mj2Var, wf9 wf9Var) {
        switch (this.Q) {
            case 0:
                if (((ps0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, mj2Var, wf9Var);
            default:
                return super.n0(i, mj2Var, wf9Var);
        }
    }

    @Override // kf9
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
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
                super.u0(recyclerView, wf9Var, i);
                break;
        }
    }

    @Override // gb5, pa6, kf9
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
