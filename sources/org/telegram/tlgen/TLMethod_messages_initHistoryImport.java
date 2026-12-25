package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class TLMethod_messages_initHistoryImport extends TLMethod<TLRPC.TL_messages_historyImport> {
    public TLRPC.InputFile file;
    public int media_count;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(873008187);
        this.peer.serializeToStream(outputSerializedData);
        this.file.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.media_count);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_historyImport deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_historyImport.TLdeserialize(inputSerializedData, i, z);
    }
}
