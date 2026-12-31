// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qzb extends TLObject {
    public u8c data;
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
        this.data = u8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
