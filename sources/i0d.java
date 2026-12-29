// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i0d extends rvc {
    public long channel_id;
    public int read_max_id;
    public ukc saved_peer_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateReadMonoForumOutbox";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.saved_peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.read_max_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1532521610);
        outputSerializedData.writeInt64(this.channel_id);
        this.saved_peer_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.read_max_id);
    }
}
