// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class o3c extends TLObject {
    public boolean archive_and_mute_new_noncontact_peers;
    public t0c disallowed_stargifts;
    public boolean display_gifts_button;
    public int flags;
    public boolean hide_read_marks;
    public boolean keep_archived_folders;
    public boolean keep_archived_unmuted;
    public boolean new_noncontact_peers_require_premium;
    public long noncontact_peers_paid_stars;

    public static o3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (o3c) TLObject.TLdeserialize("GlobalPrivacySettings", i != -908533988 ? i != -29248689 ? null : new p3c() : new q3c(), inputSerializedData, i, z);
    }
}
