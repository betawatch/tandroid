// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a1d extends y0d {
    @Override // y0d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-97);
        this.flags = readInt32;
        this.has_viewers = TLObject.hasFlag(readInt32, 2);
        this.views_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.forwards_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reactions = Vector.deserialize(inputSerializedData, new une((byte) 11), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reactions_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.recent_viewers = Vector.deserializeLong(inputSerializedData, z);
        }
    }
}
