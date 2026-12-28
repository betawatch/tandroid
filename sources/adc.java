// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class adc extends zcc {
    @Override // zcc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = VectorLegacy.deserialize_IntAsLong(inputSerializedData, z);
    }
}
