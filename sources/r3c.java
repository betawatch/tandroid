// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
