package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_channels_checkSearchPostsFlood extends TLMethod<TLRPC.SearchPostsFlood> {
    private int flags;
    public String query;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(576090389);
        int flag = TLObject.setFlag(this.flags, 1, this.query != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.query);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.SearchPostsFlood deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.SearchPostsFlood.TLdeserialize(inputSerializedData, i, z);
    }
}
