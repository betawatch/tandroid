// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u5c extends r5c {
    public long amount;
    public r2c boost_peer;
    public String currency;
    public int flags;
    public h1d message;
    public ArrayList<g6c> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStorePaymentPremiumGiftCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new ffb((byte) 15), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.boost_peer = r2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75955309);
        int flag = TLObject.setFlag(this.flags, 1, this.boost_peer != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.message != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.users);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.boost_peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
