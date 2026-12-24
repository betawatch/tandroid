package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_wallet_enableBackup extends TLMethod<TL_wallet.WalletState> {
    private int flags;
    public byte[] new_public_key;
    public ArrayList<byte[]> parts = new ArrayList<>();
    public TL_wallet.walletOwnershipProof proof;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1157678373);
        int flag = TLObject.setFlag(this.flags, 2, this.new_public_key != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.proof != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serializeByteArray(outputSerializedData, this.parts);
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
