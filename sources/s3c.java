// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class s3c extends TLObject {
    public int date;
    public boolean from_admin;
    public ukc from_id;
    public int id;
    public TLRPC.TL_textWithEntities message;
    public long paid_message_stars;

    public static s3c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (s3c) TLObject.TLdeserialize("GroupCallMessage", i != -1870862194 ? i != 445316222 ? null : new t3c() : new TLRPC.TL_groupCallMessage_layer216(), inputSerializedData, i, z);
    }
}
