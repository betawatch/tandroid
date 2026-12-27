// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g2c extends TLObject {
    public String start_param;
    public String text;

    public static g2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (g2c) TLObject.TLdeserialize("inlineBotSwitchPM", 1008755359 != i ? null : new g2c(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inlineBotSwitchPM";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = inputSerializedData.readString(z);
        this.start_param = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1008755359);
        outputSerializedData.writeString(this.text);
        outputSerializedData.writeString(this.start_param);
    }
}
