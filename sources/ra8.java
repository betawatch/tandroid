// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra8 implements OnCompleteListener, vd, a13 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ ra8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // a13
    public final void m(x03 x03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = x03Var;
                pVar.f[4].setText(x03Var.a);
                break;
            default:
                pVar.B0 = x03Var;
                pVar.f[4].setText(x03Var.a);
                pVar.C0 = x03Var.d;
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.P0(pVar.S0[0]);
                break;
            case 2:
            default:
                pVar.K0(true);
                pVar.F0();
                break;
            case 3:
                pVar.H0(true);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            bg4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.P;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }
}
