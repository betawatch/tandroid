// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f1c extends c1c {
    public hzb id;
    public String query;
    public int video_timestamp;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaDocument";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.spoiler = TLObject.hasFlag(readInt32, 4);
        this.id = hzb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.video_cover = g3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.video_timestamp = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.query = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1468646731);
        int flag = TLObject.setFlag(this.flags, 4, this.spoiler);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.video_cover != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.query != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.video_cover.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.video_timestamp);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.query);
        }
    }
}
