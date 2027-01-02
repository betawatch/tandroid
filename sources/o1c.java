// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class o1c extends c1c {
    public g3c id;
    public hzb video;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaPhoto";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.spoiler = TLObject.hasFlag(readInt32, 2);
        this.live_photo = TLObject.hasFlag(this.flags, 4);
        this.id = g3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.video = hzb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-475053004);
        int flag = TLObject.setFlag(this.flags, 2, this.spoiler);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.video != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.video.serializeToStream(outputSerializedData);
        }
    }
}
