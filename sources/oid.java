// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class oid extends TLObject {
    public byte[] body;
    public String destination;
    private int flags;
    public nid init_state;
    public int mode;
    public long value;

    public static oid a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (oid) TLObject.TLdeserialize("payments.starGiftOnchainOfferTxMessage", -2003007979 != i ? null : new oid(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftOnchainOfferTxMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.destination = inputSerializedData.readString(z);
        this.value = inputSerializedData.readInt64(z);
        this.mode = inputSerializedData.readInt32(z);
        this.body = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.init_state = (nid) TLObject.TLdeserialize("payments.starGiftOnchainOfferTxInitState", 148300917 != readInt32 ? null : new nid(), inputSerializedData, readInt32, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2003007979);
        int flag = TLObject.setFlag(this.flags, 1, this.init_state != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.destination);
        outputSerializedData.writeInt64(this.value);
        outputSerializedData.writeInt32(this.mode);
        outputSerializedData.writeByteArray(this.body);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.init_state.serializeToStream(outputSerializedData);
        }
    }
}
