// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class r3c extends TLObject {
    public long access_hash;
    public boolean can_change_join_muted;
    public boolean can_change_messages_enabled;
    public boolean can_start_video;
    public boolean creator;
    public ukc default_send_as;
    public int flags;
    public long id;
    public String invite_link;
    public boolean join_date_asc;
    public boolean join_muted;
    public boolean messages_enabled;
    public int participants_count;
    public int record_start_date;
    public boolean record_video_active;
    public boolean rtmp_stream;
    public int schedule_date;
    public boolean schedule_start_subscribed;
    public long send_paid_messages_stars;
    public int stream_dc_id;
    public String title;
    public int unmuted_video_count;
    public int unmuted_video_limit;
    public int version;

    public static r3c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_groupCall_layer201;
        switch (i) {
            case TLRPC.TL_groupCall_layer201.constructor /* -839330845 */:
                tL_groupCall_layer201 = new TLRPC.TL_groupCall_layer201();
                break;
            case TLRPC.TL_groupCall_layer201_2.constructor /* -711498484 */:
                tL_groupCall_layer201 = new TLRPC.TL_groupCall_layer201_2();
                break;
            case a4c.constructor /* -273500649 */:
                tL_groupCall_layer201 = new a4c();
                break;
            case 1429932961:
                tL_groupCall_layer201 = new c4c();
                break;
            case 2004925620:
                tL_groupCall_layer201 = new b4c();
                break;
            default:
                tL_groupCall_layer201 = null;
                break;
        }
        return (r3c) TLObject.TLdeserialize("GroupCall", tL_groupCall_layer201, inputSerializedData, i, z);
    }
}
