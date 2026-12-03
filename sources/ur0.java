// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es0 b;

    public /* synthetic */ ur0(es0 es0Var, byte b) {
        this.a = b;
        this.b = es0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        es0 es0Var = this.b;
        switch (b) {
            case 0:
                rla rlaVar = es0Var.a0;
                kbb kbbVar = es0Var.a;
                rlaVar.a(kbbVar == null ? "" : kbbVar.E);
                break;
            default:
                es0Var.a0.b(es0Var.a.E);
                break;
        }
    }
}
