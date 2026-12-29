// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gdd extends fdd {
    @Override // fdd, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-9);
        this.flags = readInt32;
        this.gallery = TLObject.hasFlag(readInt32, 1);
        this.query_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.switch_pm = e4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.results = Vector.deserialize(inputSerializedData, new nfe((byte) 21), z);
        this.cache_time = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }
}
