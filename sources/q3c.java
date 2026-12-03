// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3c b;

    public /* synthetic */ q3c(v3c v3cVar, byte b) {
        this.a = b;
        this.b = v3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v3c v3cVar = this.b;
        switch (b) {
            case 0:
                new cq8((e) v3cVar, 11, false).show();
                break;
            default:
                v3cVar.e.requestFocus();
                ol.F3(v3cVar.e);
                break;
        }
    }
}
