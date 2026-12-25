package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class TLMethod_messages_getFeaturedEmojiStickers extends TLMethod<TLRPC.messages_FeaturedStickers> {
    public long hash;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(248473398);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.messages_FeaturedStickers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_FeaturedStickers.TLdeserialize(inputSerializedData, i, z);
    }
}
