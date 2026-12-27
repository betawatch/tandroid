// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m3c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int channel;
    public long last_timestamp_ms;
    public int scale;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "groupCallStreamChannel";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel = inputSerializedData.readInt32(z);
        this.scale = inputSerializedData.readInt32(z);
        this.last_timestamp_ms = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2132064081);
        outputSerializedData.writeInt32(this.channel);
        outputSerializedData.writeInt32(this.scale);
        outputSerializedData.writeInt64(this.last_timestamp_ms);
    }
}
