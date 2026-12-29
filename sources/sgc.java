// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class sgc extends aec {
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
