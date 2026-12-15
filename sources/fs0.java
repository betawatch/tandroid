// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                kpa kpaVar = ps0Var.a0;
                ofb ofbVar = ps0Var.a;
                kpaVar.a(ofbVar == null ? "" : ofbVar.E);
                break;
            default:
                ps0Var.a0.b(ps0Var.a.E);
                break;
        }
    }
}
