// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sib b;

    public /* synthetic */ nib(sib sibVar, byte b) {
        this.a = b;
        this.b = sibVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sib sibVar = this.b;
        switch (b) {
            case 0:
                sibVar.U0();
                break;
            default:
                sibVar.X0();
                break;
        }
    }
}
