// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cmc extends wlc {
    @Override // wlc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-385);
        this.flags = readInt32;
        this.p2p_allowed = TLObject.hasFlag(readInt32, 32);
        this.video = TLObject.hasFlag(this.flags, 64);
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        this.admin_id = inputSerializedData.readInt64(z);
        this.participant_id = inputSerializedData.readInt64(z);
        this.g_a_or_b = inputSerializedData.readByteArray(z);
        this.key_fingerprint = inputSerializedData.readInt64(z);
        this.protocol = ulc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.connections = Vector.deserialize(inputSerializedData, new xrb((byte) 21), z);
        this.start_date = inputSerializedData.readInt32(z);
    }
}
