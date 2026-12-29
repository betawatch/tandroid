// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class osb extends TLObject {
    public int day;
    public int flags;
    public int month;
    public int year;

    public static osb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (osb) TLObject.TLdeserialize("birthday", 1821253126 != i ? null : new osb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "birthday";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.day = inputSerializedData.readInt32(z);
        this.month = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.year = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1821253126);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.day);
        outputSerializedData.writeInt32(this.month);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.year);
        }
    }
}
