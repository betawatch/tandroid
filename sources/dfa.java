// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class dfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ e d;
    public final /* synthetic */ cxd e;

    public /* synthetic */ dfa(vfa vfaVar, TLRPC.TL_error tL_error, e eVar, cxd cxdVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = cxdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cxd cxdVar = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                qk.c0(vfaVar.currentAccount, tL_error, eVar, cxdVar, new Object[0]);
                break;
            default:
                qk.c0(vfaVar.currentAccount, tL_error, eVar, cxdVar, new Object[0]);
                break;
        }
    }
}
