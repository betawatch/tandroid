// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps0 b;

    public /* synthetic */ fs0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                hpa hpaVar = ps0Var.a0;
                lfb lfbVar = ps0Var.a;
                hpaVar.a(lfbVar == null ? "" : lfbVar.E);
                break;
            default:
                ps0Var.a0.b(ps0Var.a.E);
                break;
        }
    }
}
