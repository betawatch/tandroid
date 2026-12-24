package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class TLMethod_bots_getProfileWidgetQueryAnswer extends TLMethod<TLRPC.TL_messages_botWidgetQueryAnswer> {
    public TLRPC.InputUser bot;
    public byte[] data;
    public TLRPC.WidgetQueryType query_type;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2055962508);
        this.bot.serializeToStream(outputSerializedData);
        this.query_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.data);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_botWidgetQueryAnswer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_botWidgetQueryAnswer.TLdeserialize(inputSerializedData, i, z);
    }
}
