package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_stickers_replaceSticker extends TLMethod<TLRPC.TL_messages_stickerSet> {
    public TLRPC.TL_inputStickerSetItem new_sticker;
    public TLRPC.InputDocument sticker;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1184253338);
        this.sticker.serializeToStream(outputSerializedData);
        this.new_sticker.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_stickerSet deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_StickerSet.TLdeserialize(inputSerializedData, i, z);
    }
}
