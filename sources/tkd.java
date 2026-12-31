// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tkd extends skd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.timezonesList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.timezones = Vector.deserialize(inputSerializedData, new mid((byte) 9), z);
        this.hash = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2071260529);
        Vector.serialize(outputSerializedData, this.timezones);
        outputSerializedData.writeInt32(this.hash);
    }
}
