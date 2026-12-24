package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_contacts_exportNoPaidMessagesToken extends TLMethod<TLRPC.TL_exportedNoPaidMessagesToken> {
    private int flags;
    public boolean revoke;
    public boolean temporary;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2084206930);
        int flag = TLObject.setFlag(this.flags, 1, this.revoke);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.temporary);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_exportedNoPaidMessagesToken deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_exportedNoPaidMessagesToken.TLdeserialize(inputSerializedData, i, z);
    }
}
