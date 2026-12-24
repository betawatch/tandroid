// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class sga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ sga(pia piaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.c0(message.id);
                piaVar.h0(message.id, z);
                break;
            case 1:
                piaVar.c0(message.id);
                piaVar.h0(message.id, z);
                break;
            default:
                piaVar.f0(message, z);
                break;
        }
    }
}
