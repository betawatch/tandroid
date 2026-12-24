package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getEmojiURL extends TLMethod<TLRPC.TL_emojiURL> {
    public String lang_code;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-709817306);
        outputSerializedData.writeString(this.lang_code);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_emojiURL deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_emojiURL.TLdeserialize(inputSerializedData, i, z);
    }
}
