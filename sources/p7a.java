// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class p7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eaa b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ TLRPC.Message d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ p7a(eaa eaaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = updates;
        this.d = message;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        TLRPC.Updates updates = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.getMessagesController().Y3(updates, false);
                gl.d3(new d8a(eaaVar, message, z, (byte) 1));
                break;
            default:
                eaaVar.getMessagesController().Y3(updates, false);
                gl.d3(new d8a(eaaVar, message, z, (byte) 0));
                break;
        }
    }
}
