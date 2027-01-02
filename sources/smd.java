// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class smd extends TLObject {
    public byte[] seed;
    public long stake_ton_amount;
    public long ton_amount;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.emojiGameOutcome";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.seed = inputSerializedData.readByteArray(z);
        this.stake_ton_amount = inputSerializedData.readInt64(z);
        this.ton_amount = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-634726841);
        outputSerializedData.writeByteArray(this.seed);
        outputSerializedData.writeInt64(this.stake_ton_amount);
        outputSerializedData.writeInt64(this.ton_amount);
    }
}
