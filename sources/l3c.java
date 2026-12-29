// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class l3c extends k3c {
    public static final int constructor = -1297942941;
    public int flags;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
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
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeDouble(this._long);
        outputSerializedData.writeDouble(this.lat);
        outputSerializedData.writeInt64(this.access_hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.accuracy_radius);
        }
    }
}
