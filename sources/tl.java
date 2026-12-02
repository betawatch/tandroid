// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl implements am {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm b;

    public /* synthetic */ tl(dm dmVar, byte b) {
        this.a = b;
        this.b = dmVar;
    }

    @Override // am
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        dm dmVar = this.b;
        switch (b) {
            case 0:
                dmVar.e = document;
                dmVar.i(false);
                break;
            default:
                dmVar.e = document;
                dmVar.i(false);
                break;
        }
    }
}
