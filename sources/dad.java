// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dad extends cad {
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.availableEffects";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.effects = Vector.deserialize(inputSerializedData, new y6d((byte) 19), z);
        this.documents = Vector.deserialize(inputSerializedData, new wbe((byte) 11), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1109696146);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.effects);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
