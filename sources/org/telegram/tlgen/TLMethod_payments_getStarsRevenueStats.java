package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_payments_getStarsRevenueStats extends TLMethod<TLRPC.TL_payments_starsRevenueStats> {
    public boolean dark;
    private int flags;
    public TLRPC.InputPeer peer;
    public boolean ton;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-652215594);
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.ton);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_payments_starsRevenueStats deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_payments_starsRevenueStats.TLdeserialize(inputSerializedData, i, z);
    }
}
