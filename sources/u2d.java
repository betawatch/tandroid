// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u2d extends a2d {
    public long channel_id;
    public boolean enabled;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChannelViewForumAsMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.enabled = inputSerializedData.readBool(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(129403168);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeBool(this.enabled);
    }
}
