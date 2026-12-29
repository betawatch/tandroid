// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t1c extends r1c {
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
