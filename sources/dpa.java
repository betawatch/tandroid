// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class dpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ e d;
    public final /* synthetic */ a5d e;

    public /* synthetic */ dpa(wpa wpaVar, TLRPC.TL_error tL_error, e eVar, a5d a5dVar, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = a5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a5d a5dVar = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                dl.c0(wpaVar.currentAccount, tL_error, eVar, a5dVar, new Object[0]);
                break;
            default:
                dl.c0(wpaVar.currentAccount, tL_error, eVar, a5dVar, new Object[0]);
                break;
        }
    }
}
