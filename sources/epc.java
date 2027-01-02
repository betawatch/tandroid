// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class epc extends dpc {
    public int date;
    public int months;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "prepaidGiveaway";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.months = inputSerializedData.readInt32(z);
        this.quantity = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1303143084);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt32(this.months);
        outputSerializedData.writeInt32(this.quantity);
        outputSerializedData.writeInt32(this.date);
    }
}
