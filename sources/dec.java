// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class dec extends cec {
    public static final int constructor = 1313731771;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageFwdHeader";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.imported = TLObject.hasFlag(readInt32, 128);
        this.saved_out = TLObject.hasFlag(this.flags, 2048);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.from_name = inputSerializedData.readString(z);
        }
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.channel_post = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.post_author = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.saved_from_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.saved_from_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.saved_from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.saved_from_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.saved_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.psa_type = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 128, this.imported);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2048, this.saved_out);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.from_id != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.from_name != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.post_author != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 256, this.saved_from_id != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 512, this.saved_from_name != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 64, this.psa_type != null);
        this.flags = flag8;
        outputSerializedData.writeInt32(flag8);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.from_name);
        }
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.channel_post);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.post_author);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.saved_from_peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.saved_from_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.saved_from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeString(this.saved_from_name);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.saved_date);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.psa_type);
        }
    }
}
