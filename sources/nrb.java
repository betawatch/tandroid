// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class nrb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ srb b;

    public /* synthetic */ nrb(srb srbVar, byte b) {
        this.a = b;
        this.b = srbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        srb srbVar = this.b;
        switch (b) {
            case 0:
                srbVar.V0();
                break;
            default:
                srbVar.Y0();
                break;
        }
    }
}
