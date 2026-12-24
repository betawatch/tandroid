package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TLMethod_contacts_resolvePhone extends TLMethod<TLRPC.TL_contacts_resolvedPeer> {
    public String phone;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1963375804);
        outputSerializedData.writeString(this.phone);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_contacts_resolvedPeer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_contacts_resolvedPeer.TLdeserialize(inputSerializedData, i, z);
    }
}
