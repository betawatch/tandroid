// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class t8c extends m8c {
    public ewb address;
    public int flags;
    public dwb geo;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "mediaAreaGeoPoint";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.coordinates = n8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.geo = dwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.address = (ewb) TLObject.TLdeserialize("geoPointAddress", -565420653 != readInt32 ? null : new ewb(), inputSerializedData, readInt32, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-891992787);
        int flag = TLObject.setFlag(this.flags, 1, this.address != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.coordinates.serializeToStream(outputSerializedData);
        this.geo.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.address.serializeToStream(outputSerializedData);
        }
    }
}
