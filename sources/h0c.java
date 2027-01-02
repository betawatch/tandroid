// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h0c extends g0c {
    public int accuracy_radius;
    public int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputGeoPoint";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.lat = inputSerializedData.readDouble(z);
        this._long = inputSerializedData.readDouble(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.accuracy_radius = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1210199983);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeDouble(this.lat);
        outputSerializedData.writeDouble(this._long);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.accuracy_radius);
        }
    }
}
