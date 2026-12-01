// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j68 implements OnCompleteListener, ed, nz2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ j68(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // nz2
    public final void l(kz2 kz2Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = kz2Var;
                pVar.f[4].setText(kz2Var.a);
                break;
            default:
                pVar.B0 = kz2Var;
                pVar.f[4].setText(kz2Var.a);
                pVar.C0 = kz2Var.d;
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            ae4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.P;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.N0(pVar.S0[0]);
                break;
            case 2:
            default:
                pVar.I0(true);
                pVar.D0();
                break;
            case 3:
                pVar.F0(true);
                break;
        }
    }
}
