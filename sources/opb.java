// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class opb extends lpb {
    public String tone;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "aiComposeToneDefault";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.tone = inputSerializedData.readString(z);
        this.emoji_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1683135468);
        outputSerializedData.writeString(this.tone);
        outputSerializedData.writeInt64(this.emoji_id);
        outputSerializedData.writeString(this.title);
    }
}
