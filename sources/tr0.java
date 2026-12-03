// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds0 b;

    public /* synthetic */ tr0(ds0 ds0Var, byte b) {
        this.a = b;
        this.b = ds0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ds0 ds0Var = this.b;
        switch (b) {
            case 0:
                pla plaVar = ds0Var.a0;
                jbb jbbVar = ds0Var.a;
                plaVar.a(jbbVar == null ? "" : jbbVar.E);
                break;
            default:
                ds0Var.a0.b(ds0Var.a.E);
                break;
        }
    }
}
