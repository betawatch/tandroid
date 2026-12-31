// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k3c extends v2c {
    public byte[] client_seed;
    public String game_hash;
    public long ton_amount;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaStakeDice";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.game_hash = inputSerializedData.readString(z);
        this.ton_amount = inputSerializedData.readInt64(z);
        this.client_seed = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-207018934);
        outputSerializedData.writeString(this.game_hash);
        outputSerializedData.writeInt64(this.ton_amount);
        outputSerializedData.writeByteArray(this.client_seed);
    }
}
