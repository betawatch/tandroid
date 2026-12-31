package org.telegram.tgnet.tl;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class TL_ephemeral {

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_editMessage extends y8e {
        public static final int constructor = 582672693;
        public int flags;
        public boolean invert_media;
        public w7c receiver_id;
        public boolean welcome;

        @Override // y8e, org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
        public String getName() {
            return "ephemeral.editMessage";
        }

        @Override // y8e, org.telegram.tgnet.TLObject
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
}
