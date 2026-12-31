// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rrc extends TLObject {
    public String platform;
    public String reason;
    public String text;

    public static rrc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rrc) TLObject.TLdeserialize("restrictionReason", -797791052 != i ? null : new rrc(), inputSerializedData, i, z);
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
