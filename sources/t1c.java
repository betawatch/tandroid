// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t1c extends c1c {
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
