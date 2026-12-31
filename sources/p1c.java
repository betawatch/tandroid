// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p1c extends l1c {
    public c2c call;
    public int flags;
    public int scale;
    public long time_ms;
    public int video_channel;
    public int video_quality;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputGroupCallStream";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.time_ms = inputSerializedData.readInt64(z);
        this.scale = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.video_channel = inputSerializedData.readInt32(z);
            this.video_quality = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(93890858);
        outputSerializedData.writeInt32(this.flags);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.time_ms);
        outputSerializedData.writeInt32(this.scale);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.video_channel);
            outputSerializedData.writeInt32(this.video_quality);
        }
    }
}
