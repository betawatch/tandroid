package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getFullChat extends TLMethod<TLRPC.TL_messages_chatFull> {
    public long chat_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1364194508);
        outputSerializedData.writeInt64(this.chat_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_chatFull deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_chatFull.TLdeserialize(inputSerializedData, i, z);
    }
}
