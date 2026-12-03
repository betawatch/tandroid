// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b78 implements OnCompleteListener, nd, h03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ b78(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // h03
    public final void k(e03 e03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = e03Var;
                pVar.f[4].setText(e03Var.a);
                break;
            default:
                pVar.B0 = e03Var;
                pVar.f[4].setText(e03Var.a);
                pVar.C0 = e03Var.d;
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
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

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            ve4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.P;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }
}
