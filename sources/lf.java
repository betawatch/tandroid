// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
