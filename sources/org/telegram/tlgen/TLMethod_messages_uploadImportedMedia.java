package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TLMethod_messages_uploadImportedMedia extends TLMethod<TLRPC.MessageMedia> {
    public String file_name;
    public long import_id;
    public TLRPC.InputMedia media;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(713433234);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.import_id);
        outputSerializedData.writeString(this.file_name);
        this.media.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.MessageMedia deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
    }
}
