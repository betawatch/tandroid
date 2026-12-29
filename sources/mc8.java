// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc8 implements OnCompleteListener, re, g03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ mc8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            ug4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.S;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 1:
                mVar.W0(mVar.V0[0]);
                break;
            case 2:
            default:
                mVar.R0(true);
                mVar.M0();
                break;
            case 3:
                mVar.O0(true);
                break;
        }
    }

    @Override // g03
    public final void z0(d03 d03Var) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 2:
                mVar.E0 = d03Var;
                mVar.f[4].setText(d03Var.a);
                break;
            default:
                mVar.E0 = d03Var;
                mVar.f[4].setText(d03Var.a);
                mVar.F0 = d03Var.d;
                break;
        }
    }
}
