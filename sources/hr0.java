// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
                bla blaVar = rr0Var.a0;
                rab rabVar = rr0Var.a;
                blaVar.a(rabVar == null ? "" : rabVar.E);
                break;
            default:
                rr0Var.a0.b(rr0Var.a.E);
                break;
        }
    }
}
