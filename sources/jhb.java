// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jhb extends ghb {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botInlineResult";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.id = inputSerializedData.readString(z);
        this.type = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.url = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.thumb = scd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.content = scd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.send_message = sgb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(295067450);
        int flag = TLObject.setFlag(this.flags, 2, this.title != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.description != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.url != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.thumb != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.content != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.type);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.thumb.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.content.serializeToStream(outputSerializedData);
        }
        this.send_message.serializeToStream(outputSerializedData);
    }
}
