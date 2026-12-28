// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class aec extends ibc {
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
