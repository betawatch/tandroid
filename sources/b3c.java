// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b3c extends v2c {
    public x1c id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaGame";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.id = (x1c) TLObject.TLdeserialize("InputGame", readInt32 != -1020139510 ? readInt32 != 53231223 ? null : new y1c() : new z1c(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-750828557);
        this.id.serializeToStream(outputSerializedData);
    }
}
