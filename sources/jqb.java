// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jqb extends TLObject {
    public boolean add_admins;
    public boolean anonymous;
    public boolean ban_users;
    public boolean change_info;
    public boolean delete_messages;
    public boolean delete_stories;
    public boolean edit_messages;
    public boolean edit_stories;
    public int flags;
    public boolean invite_users;
    public boolean manage_call;
    public boolean manage_direct_messages;
    public boolean manage_linked_peers;
    public boolean manage_ranks;
    public boolean manage_topics;
    public boolean manage_welcome_messages;
    public boolean other;
    public boolean pin_messages;
    public boolean post_messages;
    public boolean post_stories;

    public static jqb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (jqb) TLObject.TLdeserialize("chatAdminRights", 1605510357 != i ? null : new jqb(), inputSerializedData, i, z);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof jqb) && this.flags == ((jqb) obj).flags;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatAdminRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.change_info = TLObject.hasFlag(readInt32, 1);
        this.post_messages = TLObject.hasFlag(this.flags, 2);
        this.edit_messages = TLObject.hasFlag(this.flags, 4);
        this.delete_messages = TLObject.hasFlag(this.flags, 8);
        this.ban_users = TLObject.hasFlag(this.flags, 16);
        this.invite_users = TLObject.hasFlag(this.flags, 32);
        this.pin_messages = TLObject.hasFlag(this.flags, 128);
        this.add_admins = TLObject.hasFlag(this.flags, 512);
        this.anonymous = TLObject.hasFlag(this.flags, 1024);
        this.manage_call = TLObject.hasFlag(this.flags, 2048);
        this.other = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.manage_topics = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.post_stories = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
        this.edit_stories = TLObject.hasFlag(this.flags, 32768);
        this.delete_stories = TLObject.hasFlag(this.flags, 65536);
        this.manage_direct_messages = TLObject.hasFlag(this.flags, 131072);
        this.manage_ranks = TLObject.hasFlag(this.flags, 262144);
        this.manage_linked_peers = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.manage_welcome_messages = TLObject.hasFlag(this.flags, TLObject.FLAG_20);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1605510357);
        int flag = TLObject.setFlag(this.flags, 1, this.change_info);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.post_messages);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.edit_messages);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.delete_messages);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.ban_users);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.invite_users);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 128, this.pin_messages);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 512, this.add_admins);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 1024, this.anonymous);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 2048, this.manage_call);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_12, this.other);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_13, this.manage_topics);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_14, this.post_stories);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 32768, this.edit_stories);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 65536, this.delete_stories);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, 131072, this.manage_direct_messages);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, 262144, this.manage_ranks);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, TLObject.FLAG_19, this.manage_linked_peers);
        this.flags = flag18;
        int flag19 = TLObject.setFlag(flag18, TLObject.FLAG_20, this.manage_welcome_messages);
        this.flags = flag19;
        outputSerializedData.writeInt32(flag19);
    }
}
