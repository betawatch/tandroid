// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class edc extends gac {
    public long auto_setting_from;
    public int period;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionSetMessagesTTL";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.period = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.auto_setting_from = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1007897979);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.period);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.auto_setting_from);
        }
    }
}
