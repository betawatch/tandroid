// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class e1c extends d1c {
    public static final int constructor = -1666067206;
    public boolean invert_media;
    public TLRPC.InputMedia media;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "draftMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.no_webpage = TLObject.hasFlag(readInt32, 2);
        this.invert_media = TLObject.hasFlag(this.flags, 64);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_to = k9c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.media = TLRPC.InputMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.effect = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.suggested_post = zuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.rich_message = qoc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.ai_style = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.invert_media);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.suggested_post != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 512, this.rich_message != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 1024, this.ai_style != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.media.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt64(this.effect);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.suggested_post.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.ai_style.serializeToStream(outputSerializedData);
        }
    }
}
