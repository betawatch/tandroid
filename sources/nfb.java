// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nfb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugb b;

    public /* synthetic */ nfb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.Y0.x(3, false);
                ugbVar.r0 = null;
                break;
            default:
                jgb jgbVar = ugbVar.Y0;
                if (jgbVar != null) {
                    jgbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
