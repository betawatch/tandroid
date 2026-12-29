// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c4d extends TLObject {
    public eoc rect;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageMappedTrack";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.rect = (eoc) TLObject.TLdeserialize("rect", 767576119 != readInt32 ? null : new eoc(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-973837270);
        this.rect.serializeToStream(outputSerializedData);
    }
}
