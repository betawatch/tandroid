// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class jwb extends iwb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "globalPrivacySettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.archive_and_mute_new_noncontact_peers = TLObject.hasFlag(readInt32, 1);
        this.keep_archived_unmuted = TLObject.hasFlag(this.flags, 2);
        this.keep_archived_folders = TLObject.hasFlag(this.flags, 4);
        this.hide_read_marks = TLObject.hasFlag(this.flags, 8);
        this.new_noncontact_peers_require_premium = TLObject.hasFlag(this.flags, 16);
        this.display_gifts_button = TLObject.hasFlag(this.flags, 128);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.noncontact_peers_paid_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.disallowed_stargifts = csb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-29248689);
        int flag = TLObject.setFlag(this.flags, 1, this.archive_and_mute_new_noncontact_peers);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.keep_archived_unmuted);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.keep_archived_folders);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.hide_read_marks);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.new_noncontact_peers_require_premium);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.display_gifts_button);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.disallowed_stargifts != null);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt64(this.noncontact_peers_paid_stars);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.disallowed_stargifts.serializeToStream(outputSerializedData);
        }
    }
}
