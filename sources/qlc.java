// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qlc extends TLObject {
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
