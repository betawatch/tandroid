// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class skc extends TLObject {
    public String email;
    public int flags;
    public String name;
    public String phone;
    public qmc shipping_address;

    public static skc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (skc) TLObject.TLdeserialize("paymentRequestedInfo", -1868808300 != i ? null : new skc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "paymentRequestedInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.phone = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.email = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.shipping_address = (qmc) TLObject.TLdeserialize("postAddress", 512535275 != readInt322 ? null : new qmc(), inputSerializedData, readInt322, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1868808300);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.name);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.phone);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.email);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.shipping_address.serializeToStream(outputSerializedData);
        }
    }
}
