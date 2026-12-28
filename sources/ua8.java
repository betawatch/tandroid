// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua8 implements OnCompleteListener, re, e03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ ua8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // e03
    public final void B0(b03 b03Var) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 2:
                mVar.E0 = b03Var;
                mVar.f[4].setText(b03Var.a);
                break;
            default:
                mVar.E0 = b03Var;
                mVar.f[4].setText(b03Var.a);
                mVar.F0 = b03Var.d;
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            tg4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.S;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 1:
                mVar.W0(mVar.V0[0]);
                break;
            case 2:
            default:
                mVar.R0(true);
                mVar.M0();
                break;
            case 3:
                mVar.O0(true);
                break;
        }
    }
}
