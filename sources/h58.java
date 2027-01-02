// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h58 implements OnCompleteListener, te, rx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ h58(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // rx2
    public final void d0(ox2 ox2Var) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 2:
                mVar.E0 = ox2Var;
                mVar.f[4].setText(ox2Var.a);
                break;
            default:
                mVar.E0 = ox2Var;
                mVar.f[4].setText(ox2Var.a);
                mVar.F0 = ox2Var.d;
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            xc4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.S;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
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
}
