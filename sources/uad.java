// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uad extends TLObject {
    public hrc rect;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageMappedTrack";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.rect = (hrc) TLObject.TLdeserialize("rect", 767576119 != readInt32 ? null : new hrc(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-973837270);
        this.rect.serializeToStream(outputSerializedData);
    }
}
