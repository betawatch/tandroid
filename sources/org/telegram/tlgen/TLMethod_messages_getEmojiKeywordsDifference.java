package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
