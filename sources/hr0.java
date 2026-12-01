// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr0 b;

    public /* synthetic */ hr0(rr0 rr0Var, byte b) {
        this.a = b;
        this.b = rr0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rr0 rr0Var = this.b;
        switch (b) {
            case 0:
                ala alaVar = rr0Var.a0;
                qab qabVar = rr0Var.a;
                alaVar.a(qabVar == null ? "" : qabVar.E);
                break;
            default:
                rr0Var.a0.b(rr0Var.a.E);
                break;
        }
    }
}
