// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j9c extends p8c {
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
