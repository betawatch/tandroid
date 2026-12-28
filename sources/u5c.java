// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u5c extends r5c {
    @Override // r5c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt32(z);
        this.access_hash = inputSerializedData.readInt64(z);
    }
}
