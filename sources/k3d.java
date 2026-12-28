// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k3d extends j3d {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.emojiStatuses";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.statuses = Vector.deserialize(inputSerializedData, new vsc((byte) 15), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1866176559);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.statuses);
    }
}
