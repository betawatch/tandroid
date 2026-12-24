// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jia implements RequestDelegate {
    public final /* synthetic */ TLMethod_stickers_createStickerSet a;
    public final /* synthetic */ kia b;

    public jia(kia kiaVar, TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet) {
        this.b = kiaVar;
        this.a = tLMethod_stickers_createStickerSet;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new zz8(this, tL_error, this.a, tLObject));
    }
}
