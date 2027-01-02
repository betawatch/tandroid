// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class awb extends yvb {
    public final /* synthetic */ byte a;

    public awb(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.unread_poll_votes_count = 0;
                break;
            default:
                this.peer = null;
                this.unread_poll_votes_count = 0;
                break;
        }
    }

    @Override // yvb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-129);
                this.flags = readInt32;
                this.my = TLObject.hasFlag(readInt32, 2);
                this.closed = TLObject.hasFlag(this.flags, 4);
                this.pinned = TLObject.hasFlag(this.flags, 8);
                this.isShort = TLObject.hasFlag(this.flags, 32);
                this.hidden = TLObject.hasFlag(this.flags, 64);
                this.id = inputSerializedData.readInt32(z);
                this.date = inputSerializedData.readInt32(z);
                this.title = inputSerializedData.readString(z);
                this.icon_color = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.icon_emoji_id = inputSerializedData.readInt64(z);
                }
                this.top_message = inputSerializedData.readInt32(z);
                this.read_inbox_max_id = inputSerializedData.readInt32(z);
                this.read_outbox_max_id = inputSerializedData.readInt32(z);
                this.unread_count = inputSerializedData.readInt32(z);
                this.unread_mentions_count = inputSerializedData.readInt32(z);
                this.unread_reactions_count = inputSerializedData.readInt32(z);
                this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.draft = ysb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (this.peer == null) {
                    this.peer = this.from_id;
                    break;
                }
                break;
            default:
                int readInt322 = inputSerializedData.readInt32(z);
                this.flags = readInt322;
                this.my = TLObject.hasFlag(readInt322, 2);
                this.closed = TLObject.hasFlag(this.flags, 4);
                this.pinned = TLObject.hasFlag(this.flags, 8);
                this.isShort = TLObject.hasFlag(this.flags, 32);
                this.hidden = TLObject.hasFlag(this.flags, 64);
                this.title_missing = TLObject.hasFlag(this.flags, 128);
                this.id = inputSerializedData.readInt32(z);
                this.date = inputSerializedData.readInt32(z);
                this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.title = inputSerializedData.readString(z);
                this.icon_color = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.icon_emoji_id = inputSerializedData.readInt64(z);
                }
                this.top_message = inputSerializedData.readInt32(z);
                this.read_inbox_max_id = inputSerializedData.readInt32(z);
                this.read_outbox_max_id = inputSerializedData.readInt32(z);
                this.unread_count = inputSerializedData.readInt32(z);
                this.unread_mentions_count = inputSerializedData.readInt32(z);
                this.unread_reactions_count = inputSerializedData.readInt32(z);
                this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.draft = ysb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (this.peer == null) {
                    this.peer = this.from_id;
                    break;
                }
                break;
        }
    }
}
