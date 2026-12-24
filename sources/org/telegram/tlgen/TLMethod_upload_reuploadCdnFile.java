package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class TLMethod_upload_reuploadCdnFile extends TLMethod<Vector<TLRPC.TL_fileHash>> {
    public byte[] file_token;
    public byte[] request_token;

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.TL_fileHash> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new xtb((byte) 20));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1691921240);
        outputSerializedData.writeByteArray(this.file_token);
        outputSerializedData.writeByteArray(this.request_token);
    }
}
