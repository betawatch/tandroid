// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class psb extends esb {
    public xad display_metadata;
    public boolean nosound;
    public int preload_prefix_size;
    public boolean supports_streaming;
    public String video_codec;
    public double video_start_ts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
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
            this.display_metadata = (xad) TLObject.TLdeserialize("videoMessageDisplayMetadata", -735180565 != readInt322 ? null : new xad(), inputSerializedData, readInt322, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(884090137);
        int flag = TLObject.setFlag(this.flags, 1, this.round_message);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.supports_streaming);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.nosound);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.video_codec != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 64, this.display_metadata != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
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
