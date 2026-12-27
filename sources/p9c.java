// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p9c extends TLObject {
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
