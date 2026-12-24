package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_users_getSavedMusic extends TLMethod<TLRPC.SavedMusic> {
    public long hash;
    public TLRPC.InputUser id;
    public int limit;
    public int offset;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2022539235);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.SavedMusic deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.SavedMusic.TLdeserialize(inputSerializedData, i, z);
    }
}
