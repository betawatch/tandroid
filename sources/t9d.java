// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t9d extends s9d {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.timezonesList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.timezones = Vector.deserialize(inputSerializedData, new y6d((byte) 16), z);
        this.hash = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2071260529);
        Vector.serialize(outputSerializedData, this.timezones);
        outputSerializedData.writeInt32(this.hash);
    }
}
