// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ jga(pia piaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.getMessagesController().b4(updates, false);
                break;
            default:
                piaVar.getMessagesController().b4(updates, false);
                break;
        }
    }
}
