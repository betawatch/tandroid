// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jle extends TLMethod {
    public qzb file;
    public int flags;
    public boolean save;
    public boolean suggest;
    public g6c user_id;
    public qzb video;
    public hbd video_emoji_markup;
    public double video_start_ts;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return psd.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "photos.uploadContactProfilePhoto";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-515093903);
        int flag = TLObject.setFlag(this.flags, 8, this.suggest);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.save);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.file != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.video != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.video_emoji_markup != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        this.user_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.file.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.video.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeDouble(this.video_start_ts);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.video_emoji_markup.serializeToStream(outputSerializedData);
        }
    }
}
