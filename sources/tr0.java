// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                qla qlaVar = ds0Var.a0;
                kbb kbbVar = ds0Var.a;
                qlaVar.a(kbbVar == null ? "" : kbbVar.E);
                break;
            default:
                ds0Var.a0.b(ds0Var.a.E);
                break;
        }
    }
}
