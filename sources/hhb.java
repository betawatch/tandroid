// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class hhb extends ghb {
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botInlineMediaResult";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.transcribed = TLObject.hasFlag(readInt32, 16);
        this.id = inputSerializedData.readString(z);
        this.type = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.transcription_timestamps = Vector.deserialize(inputSerializedData, new ffb((byte) 3), z);
        }
        this.send_message = sgb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1832358669);
        int flag = TLObject.setFlag(this.flags, 16, this.transcribed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.photo != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.document != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.title != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.description != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.transcription_timestamps != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.type);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.document.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            Vector.serialize(outputSerializedData, this.transcription_timestamps);
        }
        this.send_message.serializeToStream(outputSerializedData);
    }
}
