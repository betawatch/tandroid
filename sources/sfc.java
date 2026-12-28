// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sfc extends rfc {
    @Override // rfc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-17);
        this.flags = readInt32;
        this.min = TLObject.hasFlag(readInt32, 1);
        this.can_see_list = TLObject.hasFlag(this.flags, 4);
        this.reactions_as_tags = TLObject.hasFlag(this.flags, 8);
        this.results = Vector.deserialize(inputSerializedData, new wbe((byte) 20), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.recent_reactions = Vector.deserialize(inputSerializedData, new wbe((byte) 21), z);
        }
    }
}
