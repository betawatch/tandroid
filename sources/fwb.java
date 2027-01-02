// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class fwb extends dwb {
    public int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "geoPoint";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this._long = inputSerializedData.readDouble(z);
        this.lat = inputSerializedData.readDouble(z);
        this.access_hash = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.accuracy_radius = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1297942941);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeDouble(this._long);
        outputSerializedData.writeDouble(this.lat);
        outputSerializedData.writeInt64(this.access_hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.accuracy_radius);
        }
    }
}
