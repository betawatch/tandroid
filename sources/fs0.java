// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                lpa lpaVar = ps0Var.a0;
                pfb pfbVar = ps0Var.a;
                lpaVar.a(pfbVar == null ? "" : pfbVar.E);
                break;
            default:
                ps0Var.a0.b(ps0Var.a.E);
                break;
        }
    }
}
