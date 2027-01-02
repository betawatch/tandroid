// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qyb extends nyb {
    public qzb file;
    public int flags;
    public qzb video;
    public hbd video_emoji_markup;
    public double video_start_ts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputChatUploadedPhoto";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.file = qzb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.video = qzb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.video_start_ts = inputSerializedData.readDouble(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.video_emoji_markup = hbd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1110593856);
        int flag = TLObject.setFlag(this.flags, 1, this.file != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.video != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.video_emoji_markup != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.file.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.video.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeDouble(this.video_start_ts);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.video_emoji_markup.serializeToStream(outputSerializedData);
        }
    }
}
