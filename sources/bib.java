// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bib extends TLObject {
    public boolean change_gift_settings;
    public boolean delete_received_messages;
    public boolean delete_sent_messages;
    public boolean edit_bio;
    public boolean edit_name;
    public boolean edit_profile_photo;
    public boolean edit_username;
    private int flags;
    public boolean manage_stories;
    public boolean read_messages;
    public boolean reply;
    public boolean sell_gifts;
    public boolean transfer_and_upgrade_gifts;
    public boolean transfer_stars;
    public boolean view_gifts;

    public final boolean equals(Object obj) {
        if (!(obj instanceof bib)) {
            return false;
        }
        bib bibVar = (bib) obj;
        return this.reply == bibVar.reply && this.read_messages == bibVar.read_messages && this.delete_sent_messages == bibVar.delete_sent_messages && this.delete_received_messages == bibVar.delete_received_messages && this.edit_name == bibVar.edit_name && this.edit_bio == bibVar.edit_bio && this.edit_profile_photo == bibVar.edit_profile_photo && this.edit_username == bibVar.edit_username && this.view_gifts == bibVar.view_gifts && this.sell_gifts == bibVar.sell_gifts && this.change_gift_settings == bibVar.change_gift_settings && this.transfer_and_upgrade_gifts == bibVar.transfer_and_upgrade_gifts && this.transfer_stars == bibVar.transfer_stars && this.manage_stories == bibVar.manage_stories;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "businessBotRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.reply = TLObject.hasFlag(readInt32, 1);
        this.read_messages = TLObject.hasFlag(this.flags, 2);
        this.delete_sent_messages = TLObject.hasFlag(this.flags, 4);
        this.delete_received_messages = TLObject.hasFlag(this.flags, 8);
        this.edit_name = TLObject.hasFlag(this.flags, 16);
        this.edit_bio = TLObject.hasFlag(this.flags, 32);
        this.edit_profile_photo = TLObject.hasFlag(this.flags, 64);
        this.edit_username = TLObject.hasFlag(this.flags, 128);
        this.view_gifts = TLObject.hasFlag(this.flags, 256);
        this.sell_gifts = TLObject.hasFlag(this.flags, 512);
        this.change_gift_settings = TLObject.hasFlag(this.flags, 1024);
        this.transfer_and_upgrade_gifts = TLObject.hasFlag(this.flags, 2048);
        this.transfer_stars = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.manage_stories = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1604170505);
        int flag = TLObject.setFlag(this.flags, 1, this.reply);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.read_messages);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.delete_sent_messages);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.delete_received_messages);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.edit_name);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.edit_bio);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.edit_profile_photo);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 128, this.edit_username);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 256, this.view_gifts);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 512, this.sell_gifts);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 1024, this.change_gift_settings);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 2048, this.transfer_and_upgrade_gifts);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_12, this.transfer_stars);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, TLObject.FLAG_13, this.manage_stories);
        this.flags = flag14;
        outputSerializedData.writeInt32(flag14);
    }
}
