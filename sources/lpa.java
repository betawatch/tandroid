// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class lpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ e d;
    public final /* synthetic */ TLMethod_messages_editMessage e;

    public /* synthetic */ lpa(eqa eqaVar, TLRPC.TL_error tL_error, e eVar, TLMethod_messages_editMessage tLMethod_messages_editMessage, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = tLMethod_messages_editMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                el.c0(eqaVar.currentAccount, tL_error, eVar, tLMethod_messages_editMessage, new Object[0]);
                break;
            default:
                el.c0(eqaVar.currentAccount, tL_error, eVar, tLMethod_messages_editMessage, new Object[0]);
                break;
        }
    }
}
