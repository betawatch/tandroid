package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class TL_ephemeral {

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_editMessage extends xzd {
        public static final int constructor = 582672693;
        public int flags;
        public boolean invert_media;
        public sbc receiver_id;
        public boolean welcome;

        @Override // xzd, org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
        public String getName() {
            return "ephemeral.editMessage";
        }

        @Override // xzd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.message != null);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.entities != null);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.reply_markup != null);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.media != null);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.rich_message != null);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.invert_media);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 64, this.welcome);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 128, this.peer != null);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 256, this.transcribed);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 512, this.transcription_timestamps != null);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            if (TLObject.hasFlag(this.flags, 128)) {
                this.peer.serializeToStream(outputSerializedData);
            }
            this.receiver_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.message);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, this.transcription_timestamps);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.rich_message.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_ephemeralMessage_layer229_old extends l2c {
        public static final int constructor = -1896618863;

        @Override // l2c, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 1);
            this.welcome = TLObject.hasFlag(this.flags, 32);
            this.invert_media = TLObject.hasFlag(this.flags, 128);
            this.id = inputSerializedData.readInt32(z);
            this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.receiver_id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.top_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_to = TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.rich_message = qoc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // l2c, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.out);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.entities != null);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.media != null);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.reply_markup != null);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.welcome);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 64, this.reply_to != null);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 128, this.invert_media);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 256, this.rich_message != null);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32(this.id);
            this.from_id.serializeToStream(outputSerializedData);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.receiver_id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.top_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_to.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.rich_message.serializeToStream(outputSerializedData);
            }
        }
    }
}
