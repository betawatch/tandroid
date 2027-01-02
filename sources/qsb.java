// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qsb extends psb {
    public final /* synthetic */ byte a;

    public /* synthetic */ qsb(byte b) {
        this.a = b;
    }

    @Override // psb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z);
                this.flags = readInt32;
                this.round_message = TLObject.hasFlag(readInt32, 1);
                this.supports_streaming = TLObject.hasFlag(this.flags, 2);
                this.duration = inputSerializedData.readInt32(z);
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                break;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-113);
                this.flags = readInt322;
                this.round_message = TLObject.hasFlag(readInt322, 1);
                this.supports_streaming = TLObject.hasFlag(this.flags, 2);
                this.nosound = TLObject.hasFlag(this.flags, 8);
                this.duration = inputSerializedData.readDouble(z);
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.preload_prefix_size = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            case 2:
                int readInt323 = inputSerializedData.readInt32(z) & (-97);
                this.flags = readInt323;
                this.round_message = TLObject.hasFlag(readInt323, 1);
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
                    break;
                }
                break;
            case 3:
                int readInt324 = inputSerializedData.readInt32(z) & (-65);
                this.flags = readInt324;
                this.round_message = TLObject.hasFlag(readInt324, 1);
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
                    break;
                }
                break;
            default:
                this.duration = inputSerializedData.readInt32(z);
                this.w = inputSerializedData.readInt32(z);
                this.h = inputSerializedData.readInt32(z);
                break;
        }
    }

    @Override // psb, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(250621158);
                int flag = TLObject.setFlag(this.flags, 1, this.round_message);
                this.flags = flag;
                int flag2 = TLObject.setFlag(flag, 2, this.supports_streaming);
                this.flags = flag2;
                outputSerializedData.writeInt32(flag2);
                outputSerializedData.writeInt32((int) this.duration);
                outputSerializedData.writeInt32(this.w);
                outputSerializedData.writeInt32(this.h);
                break;
            case 4:
                outputSerializedData.writeInt32(1494273227);
                outputSerializedData.writeInt32((int) this.duration);
                outputSerializedData.writeInt32(this.w);
                outputSerializedData.writeInt32(this.h);
                break;
            default:
                super.serializeToStream(outputSerializedData);
                break;
        }
    }
}
