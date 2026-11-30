// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g58 implements OnCompleteListener, fd, uy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ g58(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            ed4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.P;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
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

    @Override // uy2
    public final void v(ry2 ry2Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = ry2Var;
                pVar.f[4].setText(ry2Var.a);
                break;
            default:
                pVar.B0 = ry2Var;
                pVar.f[4].setText(ry2Var.a);
                pVar.C0 = ry2Var.d;
                break;
        }
    }
}
