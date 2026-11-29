// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mva implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;

    public /* synthetic */ mva(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.f2.setLoading(false);
                break;
            default:
                sxaVar.f2.setLoading(false);
                break;
        }
    }
}
