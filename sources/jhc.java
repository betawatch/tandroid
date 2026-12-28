// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jhc extends ihc {
    @Override // ihc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.blocks = Vector.deserialize(inputSerializedData, new vce((byte) 2), z);
    }
}
