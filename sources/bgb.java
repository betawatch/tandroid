// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class bgb implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cgb b;

    public /* synthetic */ bgb(cgb cgbVar, byte b) {
        this.a = b;
        this.b = cgbVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        cgb cgbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                cgbVar.d(tL_messages_stickerSet);
                break;
            default:
                cgbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
