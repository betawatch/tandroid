package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_payments_getStarsRevenueWithdrawalUrl extends TLMethod<TLRPC.TL_payments_starsRevenueWithdrawalUrl> {
    public long amount;
    public int flags;
    public TLRPC.InputCheckPasswordSRP password;
    public TLRPC.InputPeer peer;
    public boolean ton;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(607378578);
        int flag = TLObject.setFlag(this.flags, 1, this.ton);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.amount);
        }
        this.password.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_payments_starsRevenueWithdrawalUrl deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_payments_starsRevenueWithdrawalUrl.TLdeserialize(inputSerializedData, i, z);
    }
}
