// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lmc extends kmc {
    @Override // kmc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-249);
        this.flags = readInt32;
        this.min = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.results = Vector.deserialize(inputSerializedData, new nfe((byte) 25), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.total_voters = inputSerializedData.readInt32(z);
        }
    }
}
