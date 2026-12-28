// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class cbc extends bbc {
    @Override // bbc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = vac.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.geo = t0c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
