// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iwb extends gwb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "emojiGroupGreeting";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.icon_emoji_id = inputSerializedData.readInt64(z);
        this.emoticons = Vector.deserializeString(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2133693241);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeInt64(this.icon_emoji_id);
        Vector.serializeString(outputSerializedData, this.emoticons);
    }
}
