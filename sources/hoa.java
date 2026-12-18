// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hoa implements RequestDelegate {
    public final /* synthetic */ TLRPC.TL_stickers_createStickerSet a;
    public final /* synthetic */ ioa b;

    public hoa(ioa ioaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = ioaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new y49((Object) this, (Object) tL_error, (Object) this.a, (Object) tLObject, false, (byte) 21));
    }
}
