// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj b;

    public /* synthetic */ lf(pj pjVar, byte b) {
        this.a = b;
        this.b = pjVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        pj pjVar = this.b;
        switch (b) {
            case 0:
                pjVar.requestFocus();
                ol.F3(pjVar);
                break;
            case 1:
                pjVar.requestFocus();
                ol.F3(pjVar);
                break;
            default:
                ol.d3(new c1(pjVar, (byte) 10));
                break;
        }
    }
}
