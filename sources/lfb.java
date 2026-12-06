// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class lfb implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mfb b;

    public /* synthetic */ lfb(mfb mfbVar, byte b) {
        this.a = b;
        this.b = mfbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        mfb mfbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                mfbVar.d(tL_messages_stickerSet);
                break;
            default:
                mfbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
