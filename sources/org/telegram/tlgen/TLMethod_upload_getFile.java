package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_upload_getFile extends TLMethod<TLRPC.upload_File> {
    public boolean cdn_supported;
    private int flags;
    public int limit;
    public TLRPC.InputFileLocation location;
    public long offset;
    public boolean precise;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1101843010);
        int flag = TLObject.setFlag(this.flags, 1, this.precise);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.cdn_supported);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.location.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.upload_File deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.upload_File.TLdeserialize(inputSerializedData, i, z);
    }
}
