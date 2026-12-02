// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b78 implements OnCompleteListener, md, g03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ b78(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // g03
    public final void k(d03 d03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = d03Var;
                pVar.f[4].setText(d03Var.a);
                break;
            default:
                pVar.B0 = d03Var;
                pVar.f[4].setText(d03Var.a);
                pVar.C0 = d03Var.d;
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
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
