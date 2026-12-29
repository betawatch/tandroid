// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n4c extends TLObject {
    public pcc data;
    public long peer;
    public double time;
    public String type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputAppEvent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.time = inputSerializedData.readDouble(z);
        this.type = inputSerializedData.readString(z);
        this.peer = inputSerializedData.readInt64(z);
        this.data = pcc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(488313413);
        outputSerializedData.writeDouble(this.time);
        outputSerializedData.writeString(this.type);
        outputSerializedData.writeInt64(this.peer);
        this.data.serializeToStream(outputSerializedData);
    }
}
