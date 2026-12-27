// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t4c extends TLObject {
    public String country;
    public int nearest_dc;
    public int this_dc;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "nearestDc";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.country = inputSerializedData.readString(z);
        this.this_dc = inputSerializedData.readInt32(z);
        this.nearest_dc = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1910892683);
        outputSerializedData.writeString(this.country);
        outputSerializedData.writeInt32(this.this_dc);
        outputSerializedData.writeInt32(this.nearest_dc);
    }
}
