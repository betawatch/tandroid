// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class chc extends ahc {
    @Override // ahc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-17);
        this.flags = readInt32;
        this.min = TLObject.hasFlag(readInt32, 1);
        this.can_see_list = TLObject.hasFlag(this.flags, 4);
        this.reactions_as_tags = TLObject.hasFlag(this.flags, 8);
        this.results = Vector.deserialize(inputSerializedData, new une((byte) 11), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.recent_reactions = Vector.deserialize(inputSerializedData, new nkb((byte) 29), z);
        }
    }
}
