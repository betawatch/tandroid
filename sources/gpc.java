// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gpc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public hpc attribute;
    public int count;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAttributeCounter";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.attribute = (hpc) TLObject.TLdeserialize("StarGiftAttributeId", readInt32 != 520210263 ? readInt32 != 1219145276 ? readInt32 != 1242965043 ? null : new kpc() : new jpc() : new ipc(), inputSerializedData, readInt32, z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(783398488);
        this.attribute.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
    }
}
