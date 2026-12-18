package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class TL_ephemeral {

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static abstract class EphemeralMessage extends TLObject {
        public int anchor_msg_id;
        public long chat_instance;
        public int date;
        public ArrayList<TLRPC.MessageEntity> entities;
        public int flags;
        public TLRPC.Peer from_id;
        public int id;
        public boolean invert_media;
        public TLRPC.MessageMedia media;
        public String message;
        public boolean noforwards;
        public boolean out;
        public TLRPC.Peer peer_id;
        public long receiver_id;
        public TLRPC.ReplyMarkup reply_markup;
        public TLRPC.MessageReplyHeader reply_to;
        public TL_iv.RichMessage rich_message;
        public int top_msg_id;
        public boolean transcribed;
        public ArrayList<TLRPC.TL_transcriptionTimestamp> transcription_timestamps;
        public long via_bot_id;
        public boolean welcome;

        public static EphemeralMessage TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (EphemeralMessage) TLObject.TLdeserialize(EphemeralMessage.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static EphemeralMessage fromConstructor(int i) {
            switch (i) {
                case TL_ephemeralMessage_layer229_old.constructor /* -1896618863 */:
                    return new TL_ephemeralMessage_layer229_old();
                case TL_ephemeralMessage_layer228.constructor /* -641278950 */:
                    return new TL_ephemeralMessage_layer228();
                case TL_ephemeralMessage_layer239.constructor /* -584597783 */:
                    return new TL_ephemeralMessage_layer239();
                case TL_ephemeralMessage.constructor /* -73705384 */:
                    return new TL_ephemeralMessage();
                default:
                    return null;
            }
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_editMessage extends TLRPC.TL_messages_editMessage {
        public static final int constructor = 582672693;
        public int flags;
        public boolean invert_media;
        public TLRPC.InputUser receiver_id;
        public boolean welcome;

        @Override // org.telegram.tgnet.TLRPC.TL_messages_editMessage, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_ephemeralMessage extends EphemeralMessage {
        public static final int constructor = -73705384;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 1);
            this.welcome = TLObject.hasFlag(this.flags, 32);
            this.invert_media = TLObject.hasFlag(this.flags, 128);
            this.noforwards = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.transcribed = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.id = inputSerializedData.readInt32(z);
            this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.peer_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.receiver_id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.top_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.transcription_timestamps = Vector.deserialize(inputSerializedData, new gzb((byte) 6), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.entities = Vector.deserialize(inputSerializedData, new bb7((byte) 28), z);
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
                this.rich_message = TL_iv.RichMessage.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.chat_instance = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.anchor_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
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
            int flag9 = TLObject.setFlag(flag8, 512, this.peer_id != null);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_12, this.noforwards);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_13, this.transcribed);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_14, this.transcription_timestamps != null);
            this.flags = flag12;
            outputSerializedData.writeInt32(flag12);
            outputSerializedData.writeInt32(this.id);
            this.from_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.peer_id.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt64(this.receiver_id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.top_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                Vector.serialize(outputSerializedData, this.transcription_timestamps);
            }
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
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt64(this.chat_instance);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.anchor_msg_id);
            }
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_ephemeralMessage_layer228 extends TL_ephemeralMessage {
        public static final int constructor = -641278950;

        @Override // org.telegram.tgnet.tl.TL_ephemeral.TL_ephemeralMessage, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt32(z);
            this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.receiver_id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.top_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.entities = Vector.deserialize(inputSerializedData, new bb7((byte) 28), z);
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
        }

        @Override // org.telegram.tgnet.tl.TL_ephemeral.TL_ephemeralMessage, org.telegram.tgnet.TLObject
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
            int flag5 = TLObject.setFlag(flag4, 64, this.reply_to != null);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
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
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_ephemeralMessage_layer229_old extends TL_ephemeralMessage {
        public static final int constructor = -1896618863;

        @Override // org.telegram.tgnet.tl.TL_ephemeral.TL_ephemeralMessage, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 1);
            this.welcome = TLObject.hasFlag(this.flags, 32);
            this.invert_media = TLObject.hasFlag(this.flags, 128);
            this.id = inputSerializedData.readInt32(z);
            this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.receiver_id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.top_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.entities = Vector.deserialize(inputSerializedData, new bb7((byte) 28), z);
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
                this.rich_message = TL_iv.RichMessage.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.tl.TL_ephemeral.TL_ephemeralMessage, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_ephemeralMessage_layer239 extends TL_ephemeralMessage {
        public static final int constructor = -584597783;

        @Override // org.telegram.tgnet.tl.TL_ephemeral.TL_ephemeralMessage, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) & (-24577);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 1);
            this.welcome = TLObject.hasFlag(this.flags, 32);
            this.invert_media = TLObject.hasFlag(this.flags, 128);
            this.noforwards = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.id = inputSerializedData.readInt32(z);
            this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.peer_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.receiver_id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.top_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.entities = Vector.deserialize(inputSerializedData, new bb7((byte) 28), z);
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
                this.rich_message = TL_iv.RichMessage.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.chat_instance = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.anchor_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.tl.TL_ephemeral.TL_ephemeralMessage, org.telegram.tgnet.TLObject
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
            int flag9 = TLObject.setFlag(flag8, 512, this.peer_id != null);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_12, this.noforwards) & (-24577);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt32(this.id);
            this.from_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.peer_id.serializeToStream(outputSerializedData);
            }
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
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt64(this.chat_instance);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32(this.anchor_msg_id);
            }
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_welcomeMessages extends WelcomeMessages {
        public static final int constructor = 273664114;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.messages = Vector.deserialize(inputSerializedData, new bb7((byte) 29), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.messages);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static abstract class WelcomeMessages extends TLObject {
        public long hash;
        public ArrayList<EphemeralMessage> messages = new ArrayList<>();

        public static WelcomeMessages TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (WelcomeMessages) TLObject.TLdeserialize(WelcomeMessages.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static WelcomeMessages fromConstructor(int i) {
            if (i == 273664114) {
                return new TL_welcomeMessages();
            }
            if (i != 1509940017) {
                return null;
            }
            return new TL_welcomeMessagesNotModified();
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_deleteAllWelcomeMessages extends TLMethod<TLRPC.Bool> {
        public static final int constructor = 1934595873;
        public TLRPC.InputPeer peer;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.peer.serializeToStream(outputSerializedData);
        }

        @Override // org.telegram.tgnet.TLMethod
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_deleteMessage extends TLMethod<TLRPC.Bool> {
        public static final int constructor = -1829312617;
        public int flags;
        public int id;
        public TLRPC.InputPeer peer;
        public TLRPC.InputUser receiver_id;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.peer != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.peer.serializeToStream(outputSerializedData);
            }
            this.receiver_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.id);
        }

        @Override // org.telegram.tgnet.TLMethod
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_deleteWelcomeMessage extends TLMethod<TLRPC.Bool> {
        public static final int constructor = -394090015;
        public int id;
        public TLRPC.InputPeer peer;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.id);
        }

        @Override // org.telegram.tgnet.TLMethod
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_getCallbackAnswer extends TLMethod<TLRPC.TL_messages_botCallbackAnswer> {
        public static final int constructor = 1067738312;
        public byte[] data;
        public int flags;
        public int id;
        public TLRPC.InputPeer peer;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.data != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeByteArray(this.data);
            }
        }

        @Override // org.telegram.tgnet.TLMethod
        public TLRPC.TL_messages_botCallbackAnswer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_getWelcomeMessages extends TLMethod<WelcomeMessages> {
        public static final int constructor = -610614899;
        public long hash;
        public TLRPC.InputPeer peer;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.hash);
        }

        @Override // org.telegram.tgnet.TLMethod
        public WelcomeMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return WelcomeMessages.TLdeserialize(inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_reportMessage extends TLMethod<TLRPC.ReportResult> {
        public static final int constructor = -2029718849;
        public int id;
        public String message;
        public byte[] option;
        public TLRPC.InputPeer peer;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeByteArray(this.option);
            outputSerializedData.writeString(this.message);
        }

        @Override // org.telegram.tgnet.TLMethod
        public TLRPC.ReportResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.ReportResult.TLdeserialize(inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes.dex */
    public static class TL_sendMessage extends TLMethod<TLRPC.Updates> {
        public static final int constructor = -204290989;
        public boolean anchor;
        public ArrayList<TLRPC.MessageEntity> entities;
        public int flags;
        public boolean invert_media;
        public TLRPC.InputMedia media;
        public String message;
        public TLRPC.InputPeer peer;
        public long query_id;
        public long random_id;
        public TLRPC.InputUser receiver_id;
        public TLRPC.ReplyMarkup reply_markup;
        public TLRPC.InputReplyTo reply_to;
        public TL_iv.TL_inputRichMessage rich_message;
        public boolean transcribed;
        public ArrayList<TLRPC.TL_transcriptionTimestamp> transcription_timestamps;
        public boolean welcome;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.entities != null);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.media != null);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.reply_markup != null);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.rich_message != null);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.reply_to != null);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 64, this.invert_media);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 128, this.welcome);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 256, this.peer != null);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 512, this.anchor);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 2048, this.transcribed);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_12, this.transcription_timestamps != null);
            this.flags = flag11;
            outputSerializedData.writeInt32(flag11);
            if (TLObject.hasFlag(this.flags, 256)) {
                this.peer.serializeToStream(outputSerializedData);
            }
            this.receiver_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.query_id);
            }
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
                Vector.serialize(outputSerializedData, this.transcription_timestamps);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.rich_message.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt64(this.random_id);
            if (TLObject.hasFlag(this.flags, 32)) {
                this.reply_to.serializeToStream(outputSerializedData);
            }
        }

        @Override // org.telegram.tgnet.TLMethod
        public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_welcomeMessagesNotModified extends WelcomeMessages {
        public static final int constructor = 1509940017;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }
}
