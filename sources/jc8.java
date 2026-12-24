// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc8 implements OnCompleteListener, vd, x03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ jc8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            zf4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.P;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // x03
    public final void t(u03 u03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = u03Var;
                pVar.f[4].setText(u03Var.a);
                break;
            default:
                pVar.B0 = u03Var;
                pVar.f[4].setText(u03Var.a);
                pVar.C0 = u03Var.d;
                break;
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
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
