// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qyb extends TLObject {
    public boolean archive_and_mute_new_noncontact_peers;
    public ivb disallowed_stargifts;
    public boolean display_gifts_button;
    public int flags;
    public boolean hide_read_marks;
    public boolean keep_archived_folders;
    public boolean keep_archived_unmuted;
    public boolean new_noncontact_peers_require_premium;
    public long noncontact_peers_paid_stars;

    public static qyb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qyb) TLObject.TLdeserialize("GlobalPrivacySettings", i != -908533988 ? i != -29248689 ? null : new ryb() : new syb(), inputSerializedData, i, z);
    }
}
