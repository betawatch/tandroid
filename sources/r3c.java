// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                pl.G3(w3cVar.e);
                break;
        }
    }
}
