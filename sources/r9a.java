// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ e d;
    public final /* synthetic */ TLRPC.TL_messages_editMessage e;

    public /* synthetic */ r9a(jaa jaaVar, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_messages_editMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jk.c0(jaaVar.currentAccount, tL_error, eVar, tL_messages_editMessage, new Object[0]);
                break;
            default:
                jk.c0(jaaVar.currentAccount, tL_error, eVar, tL_messages_editMessage, new Object[0]);
                break;
        }
    }
}
