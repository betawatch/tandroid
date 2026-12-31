// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rkb extends qkb {
    @Override // qkb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-63);
        this.flags = readInt32;
        this.inactive = TLObject.hasFlag(readInt32, 1);
        this.bot_id = inputSerializedData.readInt64(z);
        this.short_name = inputSerializedData.readString(z);
        this.icons = Vector.deserialize(inputSerializedData, new une((byte) 2), z);
    }
}
