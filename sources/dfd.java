// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dfd extends cfd {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.paymentReceipt";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.bot_id = inputSerializedData.readInt64(z);
        this.provider_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo = f2d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.invoice = u9c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.info = aic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.shipping = (yoc) TLObject.TLdeserialize("shippingOption", -1239335713 != readInt32 ? null : new yoc(), inputSerializedData, readInt32, z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.tip_amount = inputSerializedData.readInt64(z);
        }
        this.currency = inputSerializedData.readString(z);
        this.total_amount = inputSerializedData.readInt64(z);
        this.credentials_title = inputSerializedData.readString(z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1891958275);
        int flag = TLObject.setFlag(this.flags, 4, this.photo != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.info != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.shipping != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt64(this.provider_id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.description);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        this.invoice.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.info.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.shipping.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.tip_amount);
        }
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.total_amount);
        outputSerializedData.writeString(this.credentials_title);
        Vector.serialize(outputSerializedData, this.users);
    }
}
