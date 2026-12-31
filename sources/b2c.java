// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b2c extends a2c {
    public final /* synthetic */ byte a;

    public /* synthetic */ b2c(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputGeoPoint";
            default:
                return "inputGeoPointEmpty";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = inputSerializedData.readInt32(z);
                this.lat = inputSerializedData.readDouble(z);
                this._long = inputSerializedData.readDouble(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.accuracy_radius = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            default:
                super.readParams(inputSerializedData, z);
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1210199983);
                outputSerializedData.writeInt32(this.flags);
                outputSerializedData.writeDouble(this.lat);
                outputSerializedData.writeDouble(this._long);
                if (TLObject.hasFlag(this.flags, 1)) {
                    outputSerializedData.writeInt32(this.accuracy_radius);
                    break;
                }
                break;
            default:
                outputSerializedData.writeInt32(-457104426);
                break;
        }
    }
}
