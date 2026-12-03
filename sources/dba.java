// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class dba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dda b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ dba(dda ddaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.c0(message.id);
                ddaVar.h0(message.id, z);
                break;
            case 1:
                ddaVar.c0(message.id);
                ddaVar.h0(message.id, z);
                break;
            default:
                ddaVar.f0(message, z);
                break;
        }
    }
}
