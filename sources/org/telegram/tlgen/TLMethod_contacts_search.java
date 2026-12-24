package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_contacts_search extends TLMethod<TLRPC.TL_contacts_found> {
    public boolean bots;
    public boolean broadcasts;
    private int flags;
    public int limit;
    public String q;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(99978511);
        int flag = TLObject.setFlag(this.flags, 1, this.broadcasts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.bots);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.q);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_contacts_found deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_contacts_found.TLdeserialize(inputSerializedData, i, z);
    }
}
