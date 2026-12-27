// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh8 implements OnCompleteListener, ve, y23 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ sh8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // y23
    public final void D0(v23 v23Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.E0 = v23Var;
                pVar.f[4].setText(v23Var.a);
                break;
            default:
                pVar.E0 = v23Var;
                pVar.f[4].setText(v23Var.a);
                pVar.F0 = v23Var.d;
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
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

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            lk4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.S;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }
}
