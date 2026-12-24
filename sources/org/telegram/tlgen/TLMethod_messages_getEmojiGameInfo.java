package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getEmojiGameInfo extends TLMethod<TLRPC.EmojiGameInfo> {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75592537);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.EmojiGameInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.EmojiGameInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
