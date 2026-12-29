// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sdc extends mdc {
    public long channel_id;
    public int msg_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "mediaAreaChannelPost";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.channel_id = inputSerializedData.readInt64(z);
        this.msg_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1996756655);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
