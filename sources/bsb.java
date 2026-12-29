// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bsb extends asb {
    @Override // asb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-63);
        this.flags = readInt32;
        this.inactive = TLObject.hasFlag(readInt32, 1);
        this.bot_id = inputSerializedData.readInt64(z);
        this.short_name = inputSerializedData.readString(z);
        this.icons = Vector.deserialize(inputSerializedData, new nfe((byte) 1), z);
    }
}
