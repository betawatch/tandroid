// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
