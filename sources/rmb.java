// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class rmb extends nlb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatFull";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_set_username = TLObject.hasFlag(readInt32, 128);
        this.has_scheduled = TLObject.hasFlag(this.flags, 256);
        this.translations_disabled = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.has_welcome_messages = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        this.id = inputSerializedData.readInt64(z);
        this.about = inputSerializedData.readString(z);
        this.participants = xnb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.chat_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.exported_invite = cvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.bot_info = Vector.deserialize(inputSerializedData, new fce((byte) 14), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.call = j0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.groupcall_default_join_as = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.theme_emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.requests_pending = inputSerializedData.readInt32(z);
            this.recent_requesters = Vector.deserializeLong(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.available_reactions = fob.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.reactions_limit = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(640893467);
        int flag = TLObject.setFlag(this.flags, 128, this.can_set_username);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 256, this.has_scheduled);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, TLObject.FLAG_19, this.translations_disabled);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_21, this.has_welcome_messages);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4, this.chat_photo != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, TLObject.FLAG_13, this.exported_invite != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.call != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 32768, this.groupcall_default_join_as != null);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 65536, this.theme_emoticon != null);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.about);
        this.participants.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.chat_photo.serializeToStream(outputSerializedData);
        }
        this.notify_settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.exported_invite.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.bot_info);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.pinned_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.call.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.groupcall_default_join_as.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.theme_emoticon);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt32(this.requests_pending);
            Vector.serializeLong(outputSerializedData, this.recent_requesters);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.available_reactions.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            outputSerializedData.writeInt32(this.reactions_limit);
        }
    }
}
