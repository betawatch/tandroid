// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class j8c extends i8c {
    public byte[] anchor_public_key;
    private int flags;
    public ybd proof;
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
        this.proof = (ybd) TLObject.TLdeserialize("walletOwnershipProof", 1622985485 != readInt32 ? null : new ybd(), inputSerializedData, readInt32, z);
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
