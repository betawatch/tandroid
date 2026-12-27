// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kac extends x9c {
    public int available_min_id;
    public long channel_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChannelAvailableMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.available_min_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1304443240);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.available_min_id);
    }
}
