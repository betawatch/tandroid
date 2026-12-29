// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class lbc extends dbc {
    public long amount;
    public String currency;
    int flags;
    public g8c spend_purpose_peer;
    public long stars;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStorePaymentStarsTopup";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.stars = inputSerializedData.readInt64(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.spend_purpose_peer = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-106780981);
        int flag = TLObject.setFlag(this.flags, 1, this.spend_purpose_peer != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.stars);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.spend_purpose_peer.serializeToStream(outputSerializedData);
        }
    }
}
