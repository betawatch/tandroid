package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_wallet_disableBackup extends TLMethod<TL_wallet.WalletState> {
    private int flags;
    public byte[] new_public_key;
    public TLRPC.InputCheckPasswordSRP password;
    public TL_wallet.walletOwnershipProof proof;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(185331930);
        int flag = TLObject.setFlag(this.flags, 1, this.password != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.new_public_key != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.proof != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.password.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeByteArray(this.new_public_key);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.proof.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.WalletState deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.WalletState.TLdeserialize(inputSerializedData, i, z);
    }
}
