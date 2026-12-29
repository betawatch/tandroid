// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ooc extends TLObject {
    public String platform;
    public String reason;
    public String text;

    public static ooc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ooc) TLObject.TLdeserialize("restrictionReason", -797791052 != i ? null : new ooc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "restrictionReason";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.platform = inputSerializedData.readString(z);
        this.reason = inputSerializedData.readString(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-797791052);
        outputSerializedData.writeString(this.platform);
        outputSerializedData.writeString(this.reason);
        outputSerializedData.writeString(this.text);
    }
}
