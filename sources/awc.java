// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class awc extends rvc {
    public String payload;
    public int qts;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateBotPurchasedPaidMedia";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.payload = inputSerializedData.readString(z);
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(675009298);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeString(this.payload);
        outputSerializedData.writeInt32(this.qts);
    }
}
