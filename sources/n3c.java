// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n3c extends TLObject {
    public String start_param;
    public String text;

    public static n3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (n3c) TLObject.TLdeserialize("inlineBotSwitchPM", 1008755359 != i ? null : new n3c(), inputSerializedData, i, z);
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
