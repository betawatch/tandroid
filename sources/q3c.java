// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q3c extends p3c {
    @Override // p3c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-193);
        this.flags = readInt32;
        this.archive_and_mute_new_noncontact_peers = TLObject.hasFlag(readInt32, 1);
        this.keep_archived_unmuted = TLObject.hasFlag(this.flags, 2);
        this.keep_archived_folders = TLObject.hasFlag(this.flags, 4);
        this.hide_read_marks = TLObject.hasFlag(this.flags, 8);
        this.new_noncontact_peers_require_premium = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.noncontact_peers_paid_stars = inputSerializedData.readInt64(z);
        }
    }
}
