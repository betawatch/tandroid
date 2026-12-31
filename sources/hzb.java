// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hzb extends TLObject {
    public String start_param;
    public String text;

    public static hzb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (hzb) TLObject.TLdeserialize("inlineBotSwitchPM", 1008755359 != i ? null : new hzb(), inputSerializedData, i, z);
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
