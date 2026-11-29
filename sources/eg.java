// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik b;

    public /* synthetic */ eg(ik ikVar, byte b) {
        this.a = b;
        this.b = ikVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        ik ikVar = this.b;
        switch (b) {
            case 0:
                ikVar.requestFocus();
                hm.E3(ikVar);
                break;
            case 1:
                ikVar.requestFocus();
                hm.E3(ikVar);
                break;
            default:
                hm.c3(new c1(ikVar, (byte) 12));
                break;
        }
    }
}
