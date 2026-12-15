// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class nea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nga b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ nea(nga ngaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.c0(message.id);
                ngaVar.h0(message.id, z);
                break;
            case 1:
                ngaVar.c0(message.id);
                ngaVar.h0(message.id, z);
                break;
            default:
                ngaVar.f0(message, z);
                break;
        }
    }
}
