// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lkc extends kkc {
    @Override // kkc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-9);
        this.flags = readInt32;
        this.part = TLObject.hasFlag(readInt32, 1);
        this.rtl = TLObject.hasFlag(this.flags, 2);
        this.v2 = TLObject.hasFlag(this.flags, 4);
        this.url = inputSerializedData.readString(z);
        this.blocks = Vector.deserialize(inputSerializedData, new rfe((byte) 1), z);
        this.photos = Vector.deserialize(inputSerializedData, new rfe((byte) 2), z);
        this.documents = Vector.deserialize(inputSerializedData, new nfe((byte) 10), z);
    }
}
