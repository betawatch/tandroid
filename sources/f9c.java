// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f9c extends p8c {
    public long actor_id;
    public long channel_id;
    public int date;
    private int flags;
    public TLRPC.TL_chatInviteExported invite;
    public TLRPC.ChannelParticipant new_participant;
    public TLRPC.ChannelParticipant prev_participant;
    public int qts;
    public long user_id;
    public boolean via_chatlist;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChannelParticipant";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_chatlist = TLObject.hasFlag(readInt32, 8);
        this.channel_id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        this.actor_id = inputSerializedData.readInt64(z);
        this.user_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.prev_participant = TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.new_participant = TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.invite = TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1738720581);
        int flag = TLObject.setFlag(this.flags, 8, this.via_chatlist);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.prev_participant != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.new_participant != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.invite != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.actor_id);
        outputSerializedData.writeInt64(this.user_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.prev_participant.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.new_participant.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.invite.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.qts);
    }
}
