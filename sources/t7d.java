// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class t7d extends a2d {
    public rwb emoji_status;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateUserEmojiStatus";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.emoji_status = rwb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(674706841);
        outputSerializedData.writeInt64(this.user_id);
        this.emoji_status.serializeToStream(outputSerializedData);
    }
}
