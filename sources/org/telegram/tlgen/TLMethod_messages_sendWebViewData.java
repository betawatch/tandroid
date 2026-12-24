package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class TLMethod_messages_sendWebViewData extends TLMethod<TLRPC.Updates> {
    public TLRPC.InputUser bot;
    public String button_text;
    public String data;
    public long random_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-603831608);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeString(this.button_text);
        outputSerializedData.writeString(this.data);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
