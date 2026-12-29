// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k4d extends f4d {
    private int flags;
    public c4d primary;
    public c4d secondary;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEventDataTrackMap";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.primary = (c4d) TLObject.TLdeserialize("videoMessageMappedTrack", -973837270 != readInt32 ? null : new c4d(), inputSerializedData, readInt32, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.secondary = (c4d) TLObject.TLdeserialize("videoMessageMappedTrack", -973837270 == readInt322 ? new c4d() : null, inputSerializedData, readInt322, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-324598041);
        int flag = TLObject.setFlag(this.flags, 1, this.secondary != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.primary.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.secondary.serializeToStream(outputSerializedData);
        }
    }
}
