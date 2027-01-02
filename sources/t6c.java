// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class t6c extends s6c {
    public byte[] anchor_public_key;
    private int flags;
    public ccd proof;
    public byte[] public_key;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputWalletImported";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.public_key = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.anchor_public_key = inputSerializedData.readByteArray(z);
        }
        int readInt32 = inputSerializedData.readInt32(z);
        this.proof = (ccd) TLObject.TLdeserialize("walletOwnershipProof", 1622985485 != readInt32 ? null : new ccd(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1722182203);
        int flag = TLObject.setFlag(this.flags, 1, this.anchor_public_key != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeByteArray(this.public_key);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.anchor_public_key);
        }
        this.proof.serializeToStream(outputSerializedData);
    }
}
