// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j48 implements OnCompleteListener, fe, pz2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ j48(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // pz2
    public final void E(mz2 mz2Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = mz2Var;
                pVar.f[4].setText(mz2Var.a);
                break;
            default:
                pVar.B0 = mz2Var;
                pVar.f[4].setText(mz2Var.a);
                pVar.C0 = mz2Var.d;
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            fd4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.P;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.O0(pVar.S0[0]);
                break;
            case 2:
            default:
                pVar.J0(true);
                pVar.E0();
                break;
            case 3:
                pVar.G0(true);
                break;
        }
    }
}
