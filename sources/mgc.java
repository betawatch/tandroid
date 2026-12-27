// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mgc extends hgc {
    private int flags;
    public egc primary;
    public egc secondary;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEventDataTrackMap";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.primary = (egc) TLObject.TLdeserialize("videoMessageMappedTrack", -973837270 != readInt32 ? null : new egc(), inputSerializedData, readInt32, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.secondary = (egc) TLObject.TLdeserialize("videoMessageMappedTrack", -973837270 == readInt322 ? new egc() : null, inputSerializedData, readInt322, z);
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
