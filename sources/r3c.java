// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
