// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class iwb extends TLObject {
    public boolean archive_and_mute_new_noncontact_peers;
    public csb disallowed_stargifts;
    public boolean display_gifts_button;
    public int flags;
    public boolean hide_read_marks;
    public boolean keep_archived_folders;
    public boolean keep_archived_unmuted;
    public boolean new_noncontact_peers_require_premium;
    public long noncontact_peers_paid_stars;

    public static iwb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (iwb) TLObject.TLdeserialize("GlobalPrivacySettings", i != -908533988 ? i != -29248689 ? null : new jwb() : new kwb(), inputSerializedData, i, z);
    }
}
