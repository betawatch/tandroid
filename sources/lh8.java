// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh8 implements OnCompleteListener, wd, f23 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ lh8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            pj4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.S;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.W0(pVar.V0[0]);
                break;
            case 2:
            default:
                pVar.R0(true);
                pVar.M0();
                break;
            case 3:
                pVar.O0(true);
                break;
        }
    }

    @Override // f23
    public final void q0(c23 c23Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.E0 = c23Var;
                pVar.f[4].setText(c23Var.a);
                break;
            default:
                pVar.E0 = c23Var;
                pVar.f[4].setText(c23Var.a);
                pVar.F0 = c23Var.d;
                break;
        }
    }
}
