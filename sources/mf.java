// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj b;

    public /* synthetic */ mf(qj qjVar, byte b) {
        this.a = b;
        this.b = qjVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        qj qjVar = this.b;
        switch (b) {
            case 0:
                qjVar.requestFocus();
                pl.G3(qjVar);
                break;
            case 1:
                qjVar.requestFocus();
                pl.G3(qjVar);
                break;
            default:
                pl.e3(new c1(qjVar, (byte) 10));
                break;
        }
    }
}
