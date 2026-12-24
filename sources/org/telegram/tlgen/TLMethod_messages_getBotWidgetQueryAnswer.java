package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class TLMethod_messages_getBotWidgetQueryAnswer extends TLMethod<TLRPC.TL_messages_botWidgetQueryAnswer> {
    public byte[] data;
    public int msg_id;
    public TLRPC.InputPeer peer;
    public TLRPC.WidgetQueryType query_type;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1549075833);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        this.query_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.data);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_botWidgetQueryAnswer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_botWidgetQueryAnswer.TLdeserialize(inputSerializedData, i, z);
    }
}
