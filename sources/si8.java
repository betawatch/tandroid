// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si8 implements OnCompleteListener, ve, z23 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ si8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // z23
    public final void D0(w23 w23Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.E0 = w23Var;
                pVar.f[4].setText(w23Var.a);
                break;
            default:
                pVar.E0 = w23Var;
                pVar.f[4].setText(w23Var.a);
                pVar.F0 = w23Var.d;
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
            mk4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.S;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }
}
