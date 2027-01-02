// default package

import android.view.View;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k8a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py1 b;
    public final /* synthetic */ qfb c;
    public final /* synthetic */ db1 d;

    public /* synthetic */ k8a(db1 db1Var, py1 py1Var, qfb qfbVar, byte b) {
        this.a = b;
        this.d = db1Var;
        this.b = py1Var;
        this.c = qfbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        db1 db1Var = this.d;
        qfb qfbVar = this.c;
        py1 py1Var = this.b;
        switch (b) {
            case 0:
                ((Switch) py1Var.f).c(!r3.h, true);
                qfbVar.encrypted_requests_disabled = !r3.h;
                db1Var.A0();
                break;
            default:
                ((Switch) py1Var.f).c(!r3.h, true);
                qfbVar.call_requests_disabled = !r3.h;
                db1Var.A0();
                break;
        }
    }
}
