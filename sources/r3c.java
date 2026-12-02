// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3c b;

    public /* synthetic */ r3c(w3c w3cVar, byte b) {
        this.a = b;
        this.b = w3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w3c w3cVar = this.b;
        switch (b) {
            case 0:
                new dq8((e) w3cVar, 11, false).show();
                break;
            default:
                w3cVar.e.requestFocus();
                ol.F3(w3cVar.e);
                break;
        }
    }
}
