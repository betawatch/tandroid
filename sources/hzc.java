// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hzc extends TLObject {
    public double current;
    public double previous;

    public static hzc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (hzc) TLObject.TLdeserialize("statsAbsValueAndPrev", -884757282 != i ? null : new hzc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "statsAbsValueAndPrev";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.current = inputSerializedData.readDouble(z);
        this.previous = inputSerializedData.readDouble(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-884757282);
        outputSerializedData.writeDouble(this.current);
        outputSerializedData.writeDouble(this.previous);
    }
}
