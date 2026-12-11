// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m98 implements OnCompleteListener, ud, n03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ m98(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // n03
    public final void D(k03 k03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = k03Var;
                pVar.f[4].setText(k03Var.a);
                break;
            default:
                pVar.B0 = k03Var;
                pVar.f[4].setText(k03Var.a);
                pVar.C0 = k03Var.d;
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            lf4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.P;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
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
}
