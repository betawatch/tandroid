// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mpc extends TLObject {
    public String city;
    public String country_iso2;
    public String post_code;
    public String state;
    public String street_line1;
    public String street_line2;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "postAddress";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.street_line1 = inputSerializedData.readString(z);
        this.street_line2 = inputSerializedData.readString(z);
        this.city = inputSerializedData.readString(z);
        this.state = inputSerializedData.readString(z);
        this.country_iso2 = inputSerializedData.readString(z);
        this.post_code = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(512535275);
        outputSerializedData.writeString(this.street_line1);
        outputSerializedData.writeString(this.street_line2);
        outputSerializedData.writeString(this.city);
        outputSerializedData.writeString(this.state);
        outputSerializedData.writeString(this.country_iso2);
        outputSerializedData.writeString(this.post_code);
    }
}
