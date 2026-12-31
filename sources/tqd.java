// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tqd extends sqd {
    @Override // sqd, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-9);
        this.count = inputSerializedData.readInt32(z);
        this.gifts = Vector.deserialize(inputSerializedData, new ppd((byte) 7), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 18), z);
            this.attributes_hash = inputSerializedData.readInt64(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.counters = Vector.deserialize(inputSerializedData, new ppd((byte) 8), z);
        }
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }
}
