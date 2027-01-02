// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r2d extends e2d {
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
