package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getEmojiKeywordsDifference extends TLMethod<TLRPC.TL_emojiKeywordsDifference> {
    public int from_version;
    public String lang_code;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(352892591);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.from_version);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_emojiKeywordsDifference deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_emojiKeywordsDifference.TLdeserialize(inputSerializedData, i, z);
    }
}
