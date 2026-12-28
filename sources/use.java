// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class use implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zse b;

    public /* synthetic */ use(zse zseVar, byte b) {
        this.a = b;
        this.b = zseVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zse zseVar = this.b;
        switch (b) {
            case 0:
                new lt8((e) zseVar, 11, false).show();
                break;
            default:
                zseVar.e.requestFocus();
                nm.J3(zseVar.e);
                break;
        }
    }
}
