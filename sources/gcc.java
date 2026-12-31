// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gcc extends gac {
    public boolean expired;
    public boolean new_value;
    public boolean prev_value;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionNoForwardsRequest";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.expired = TLObject.hasFlag(readInt32, 1);
        this.prev_value = inputSerializedData.readBool(z);
        this.new_value = inputSerializedData.readBool(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1042781114);
        int flag = TLObject.setFlag(this.flags, 1, this.expired);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeBool(this.prev_value);
        outputSerializedData.writeBool(this.new_value);
    }
}
