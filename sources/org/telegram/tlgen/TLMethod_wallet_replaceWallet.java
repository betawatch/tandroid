package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_wallet_replaceWallet extends TLMethod<TL_wallet.WalletState> {
    private int flags;
    public TLRPC.InputCheckPasswordSRP password;
    public TL_wallet.InputWalletReplacement wallet;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-658034964);
        int flag = TLObject.setFlag(this.flags, 1, this.password != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.wallet.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.password.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.WalletState deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.WalletState.TLdeserialize(inputSerializedData, i, z);
    }
}
