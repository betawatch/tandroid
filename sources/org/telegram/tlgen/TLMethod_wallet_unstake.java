package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class TLMethod_wallet_unstake extends TLMethod<TL_wallet.walletStakingPrepared> {
    public long amount;
    private int flags;
    public boolean withdraw_all;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-194034900);
        int flag = TLObject.setFlag(this.flags, 1, this.withdraw_all);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.amount);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.walletStakingPrepared deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.walletStakingPrepared.TLdeserialize(inputSerializedData, i, z);
    }
}
