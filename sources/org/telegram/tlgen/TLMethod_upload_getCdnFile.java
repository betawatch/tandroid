package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TLMethod_upload_getCdnFile extends TLMethod<TLRPC.upload_CdnFile> {
    public byte[] file_token;
    public int limit;
    public long offset;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(962554330);
        outputSerializedData.writeByteArray(this.file_token);
        outputSerializedData.writeInt64(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.upload_CdnFile deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.upload_CdnFile.TLdeserialize(inputSerializedData, i, z);
    }
}
