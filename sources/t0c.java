// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t0c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y0c b;

    public /* synthetic */ t0c(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                new jn8((e) y0cVar, 11, false).show();
                break;
            default:
                y0cVar.e.requestFocus();
                hm.E3(y0cVar.e);
                break;
        }
    }
}
