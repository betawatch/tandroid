// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class aqd extends zpd {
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
