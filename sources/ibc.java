// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ibc extends b9c {
    public ulc charge;
    public wlc info;
    public byte[] payload;
    public boolean recurring_used;
    public String shipping_option_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionPaymentSentMe";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.recurring_init = TLObject.hasFlag(readInt32, 4);
        this.recurring_used = TLObject.hasFlag(this.flags, 8);
        this.currency = inputSerializedData.readString(z);
        this.total_amount = inputSerializedData.readInt64(z);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.info = wlc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.shipping_option_id = inputSerializedData.readString(z);
        }
        this.charge = ulc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.subscription_until_date = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-6288180);
        int flag = TLObject.setFlag(this.flags, 4, this.recurring_init);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.recurring_used);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.info != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.shipping_option_id != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.total_amount);
        outputSerializedData.writeByteArray(this.payload);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.info.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.shipping_option_id);
        }
        this.charge.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.subscription_until_date);
        }
    }
}
