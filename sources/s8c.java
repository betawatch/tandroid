// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class s8c extends m8c {
    public long channel_id;
    public int msg_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "mediaAreaChannelPost";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = n8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
