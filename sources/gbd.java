// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class gbd extends bbd {
    private int flags;
    public yad primary;
    public yad secondary;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEventDataTrackMap";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.primary = (yad) TLObject.TLdeserialize("videoMessageMappedTrack", -973837270 != readInt32 ? null : new yad(), inputSerializedData, readInt32, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.secondary = (yad) TLObject.TLdeserialize("videoMessageMappedTrack", -973837270 == readInt322 ? new yad() : null, inputSerializedData, readInt322, z);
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
