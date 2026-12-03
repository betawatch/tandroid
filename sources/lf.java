// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
