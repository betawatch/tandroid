// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class qvb extends jvb {
    public static final int constructor = 884090137;
    public tad display_metadata;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "documentAttributeVideo";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.round_message = TLObject.hasFlag(readInt32, 1);
        this.supports_streaming = TLObject.hasFlag(this.flags, 2);
        this.nosound = TLObject.hasFlag(this.flags, 8);
        this.duration = inputSerializedData.readDouble(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.preload_prefix_size = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.video_start_ts = inputSerializedData.readDouble(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.video_codec = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.display_metadata = (tad) TLObject.TLdeserialize("videoMessageDisplayMetadata", -735180565 != readInt322 ? null : new tad(), inputSerializedData, readInt322, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.round_message);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.supports_streaming);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.nosound);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 64, this.display_metadata != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeDouble(this.duration);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.preload_prefix_size);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeDouble(this.video_start_ts);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.video_codec);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.display_metadata.serializeToStream(outputSerializedData);
        }
    }
}
