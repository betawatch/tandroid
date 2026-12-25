// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class loa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ epa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ e d;
    public final /* synthetic */ TLMethod_messages_editMessage e;

    public /* synthetic */ loa(epa epaVar, TLRPC.TL_error tL_error, e eVar, TLMethod_messages_editMessage tLMethod_messages_editMessage, byte b) {
        this.a = b;
        this.b = epaVar;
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
        epa epaVar = this.b;
        switch (b) {
            case 0:
                el.c0(epaVar.currentAccount, tL_error, eVar, tLMethod_messages_editMessage, new Object[0]);
                break;
            default:
                el.c0(epaVar.currentAccount, tL_error, eVar, tLMethod_messages_editMessage, new Object[0]);
                break;
        }
    }
}
