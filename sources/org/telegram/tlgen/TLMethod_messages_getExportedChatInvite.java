package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getExportedChatInvite extends TLMethod<TLRPC.messages_ExportedChatInvite> {
    public String link;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1937010524);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.link);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.messages_ExportedChatInvite deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_ExportedChatInvite.TLdeserialize(inputSerializedData, i, z);
    }
}
