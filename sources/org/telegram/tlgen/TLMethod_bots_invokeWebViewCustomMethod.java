package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class TLMethod_bots_invokeWebViewCustomMethod extends TLMethod<TLRPC.TL_dataJSON> {
    public TLRPC.InputUser bot;
    public String custom_method;
    public TLRPC.TL_dataJSON params;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(142591463);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.custom_method);
        this.params.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_dataJSON deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, i, z);
    }
}
