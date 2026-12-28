// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class otc extends zsc {
    public long channel_id;
    public int id;
    public int views;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChannelMessageViews";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.id = inputSerializedData.readInt32(z);
        this.views = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-232346616);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt32(this.views);
    }
}
