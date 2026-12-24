// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class oga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ oga(pia piaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                piaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                piaVar.c0(message.id);
                piaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                piaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
