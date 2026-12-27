// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nmc extends mmc {
    public String data;
    public long hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.widgetPublicData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.data = inputSerializedData.readString(z);
        this.period = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(71908351);
        outputSerializedData.writeInt64(this.hash);
        outputSerializedData.writeString(this.data);
        outputSerializedData.writeInt32(this.period);
    }
}
