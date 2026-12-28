// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ubc extends tbc {
    @Override // tbc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.users = VectorLegacy.deserialize_IntAsLong(inputSerializedData, z);
    }
}
