// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ewb extends TLObject {
    public String city;
    public String country_iso2;
    public int flags;
    public String state;
    public String street;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "geoPointAddress";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.country_iso2 = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.state = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.city = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.street = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-565420653);
        int flag = TLObject.setFlag(this.flags, 1, this.state != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.city != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.street != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.country_iso2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.state);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.city);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.street);
        }
    }
}
