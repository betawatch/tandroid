// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class q7a implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8a b;

    public /* synthetic */ q7a(f8a f8aVar, byte b) {
        this.a = b;
        this.b = f8aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        f8a f8aVar = this.b;
        switch (b) {
            case 0:
                f8aVar.N0 = null;
                break;
            default:
                f8aVar.dismiss();
                break;
        }
    }
}
