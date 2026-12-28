// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i1c extends TLObject {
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
