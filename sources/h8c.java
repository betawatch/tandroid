// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h8c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String id;
    public String name;
    public int utc_offset;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "timezone";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.name = inputSerializedData.readString(z);
        this.utc_offset = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-7173643);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.name);
        outputSerializedData.writeInt32(this.utc_offset);
    }
}
