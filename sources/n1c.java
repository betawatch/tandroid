// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n1c extends TLObject {
    public String start_param;
    public String text;

    public static n1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (n1c) TLObject.TLdeserialize("inlineBotSwitchPM", 1008755359 != i ? null : new n1c(), inputSerializedData, i, z);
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
