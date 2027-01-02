// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class lgc extends a9c {
    public static final int constructor = -117332866;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "message";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.out = TLObject.hasFlag(readInt32, 2);
        this.mentioned = TLObject.hasFlag(this.flags, 16);
        this.media_unread = TLObject.hasFlag(this.flags, 32);
        this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
        this.from_scheduled = TLObject.hasFlag(this.flags, 262144);
        this.legacy = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.edit_hide = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        this.pinned = TLObject.hasFlag(this.flags, 16777216);
        this.noforwards = TLObject.hasFlag(this.flags, 67108864);
        this.invert_media = TLObject.hasFlag(this.flags, TLObject.FLAG_27);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.offline = TLObject.hasFlag(readInt322, 2);
        this.video_processing_pending = TLObject.hasFlag(this.flags2, 16);
        this.paid_suggested_post_stars = TLObject.hasFlag(this.flags2, 256);
        this.paid_suggested_post_ton = TLObject.hasFlag(this.flags2, 512);
        this.transcribed = TLObject.hasFlag(this.flags2, TLObject.FLAG_14);
        this.id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_29)) {
            this.from_boosts_applied = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
            this.from_rank = inputSerializedData.readString(z);
        }
        this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_28)) {
            this.saved_peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fwd_from = cec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.via_bot_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.via_business_bot_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_19)) {
            this.guestchat_via_from = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to = agc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.transcription_timestamps = Vector.deserialize(inputSerializedData, new ffb((byte) 3), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.media = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.views = inputSerializedData.readInt32(z);
            this.forwards = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.replies = xfc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.edit_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.post_author = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.grouped_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.reactions = sfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.restriction_reason = Vector.deserialize(inputSerializedData, new fce((byte) 15), z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
            this.quick_reply_shortcut_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            this.effect = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.factcheck = mvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.report_delivery_until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            this.paid_message_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.suggested_post = g1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            this.schedule_repeat_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.summary_from_language = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_13)) {
            this.rich_message = prc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        pvd.a(this);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 2, this.out);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_13, this.silent);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_14, this.post);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 262144, this.from_scheduled);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_19, this.legacy);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_21, this.edit_hide);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 16777216, this.pinned);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 67108864, this.noforwards);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_27, this.invert_media);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_28, this.saved_peer_id != null);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 4, this.fwd_from != null);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 8, this.reply_to != null);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 64, this.reply_markup != null);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, TLObject.FLAG_23, this.replies != null);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, 65536, this.post_author != null);
        this.flags = flag17;
        outputSerializedData.writeInt32(flag17);
        int flag18 = TLObject.setFlag(this.flags2, 2, this.offline);
        this.flags2 = flag18;
        int flag19 = TLObject.setFlag(flag18, 16, this.video_processing_pending);
        this.flags2 = flag19;
        int flag20 = TLObject.setFlag(flag19, 256, this.paid_suggested_post_stars);
        this.flags2 = flag20;
        int flag21 = TLObject.setFlag(flag20, 512, this.paid_suggested_post_ton);
        this.flags2 = flag21;
        int flag22 = TLObject.setFlag(flag21, TLObject.FLAG_14, this.transcribed);
        this.flags2 = flag22;
        int flag23 = TLObject.setFlag(flag22, TLObject.FLAG_12, this.from_rank != null);
        this.flags2 = flag23;
        int flag24 = TLObject.setFlag(flag23, TLObject.FLAG_19, this.guestchat_via_from != null);
        this.flags2 = flag24;
        int flag25 = TLObject.setFlag(flag24, 32768, this.transcription_timestamps != null);
        this.flags2 = flag25;
        int flag26 = TLObject.setFlag(flag25, 128, this.suggested_post != null);
        this.flags2 = flag26;
        int flag27 = TLObject.setFlag(flag26, 2048, this.summary_from_language != null);
        this.flags2 = flag27;
        int flag28 = TLObject.setFlag(flag27, TLObject.FLAG_13, this.rich_message != null);
        this.flags2 = flag28;
        outputSerializedData.writeInt32(flag28);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_29)) {
            outputSerializedData.writeInt32(this.from_boosts_applied);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
            outputSerializedData.writeString(this.from_rank);
        }
        this.peer_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_28)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fwd_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt64(this.via_bot_id);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            outputSerializedData.writeInt64(this.via_business_bot_id);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_19)) {
            this.guestchat_via_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags2, 32768)) {
            Vector.serialize(outputSerializedData, this.transcription_timestamps);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.views);
            outputSerializedData.writeInt32(this.forwards);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.replies.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.edit_date);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.post_author);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt64(this.grouped_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.reactions.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            Vector.serialize(outputSerializedData, this.restriction_reason);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
            outputSerializedData.writeInt32(this.quick_reply_shortcut_id);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            outputSerializedData.writeInt64(this.effect);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.factcheck.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            outputSerializedData.writeInt32(this.report_delivery_until_date);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            outputSerializedData.writeInt64(this.paid_message_stars);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.suggested_post.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            outputSerializedData.writeInt32(this.schedule_repeat_period);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            outputSerializedData.writeString(this.summary_from_language);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_13)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
        pvd.c(this, outputSerializedData);
    }
}
