// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class fbb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ fbb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.e2.setLoading(false);
                break;
            default:
                ndbVar.e2.setLoading(false);
                break;
        }
    }
}
