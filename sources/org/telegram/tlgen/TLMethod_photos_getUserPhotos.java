package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_photos_getUserPhotos extends TLMethod<TLRPC.photos_Photos> {
    public int limit;
    public long max_id;
    public int offset;
    public TLRPC.InputUser user_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1848823128);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt64(this.max_id);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.photos_Photos deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.photos_Photos.TLdeserialize(inputSerializedData, i, z);
    }
}
