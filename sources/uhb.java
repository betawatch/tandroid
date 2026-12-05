// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uhb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;

    public /* synthetic */ uhb(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.Y0.x(3, false);
                bjbVar.r0 = null;
                break;
            default:
                qib qibVar = bjbVar.Y0;
                if (qibVar != null) {
                    qibVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
