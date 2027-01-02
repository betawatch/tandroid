// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class hac extends b9c {
    public static final int constructor = 834962247;
    public ylc boost_peer;
    public h1d message;
    public String slug;
    public boolean unclaimed;
    public boolean via_giveaway;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageActionGiftCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_giveaway = TLObject.hasFlag(readInt32, 1);
        this.unclaimed = TLObject.hasFlag(this.flags, 32);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.boost_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.days = inputSerializedData.readInt32(z);
        this.slug = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.currency = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.cryptoCurrency = inputSerializedData.readString(z);
            this.cryptoAmount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.via_giveaway);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.unclaimed);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.boost_peer != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.message != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.boost_peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.days);
        outputSerializedData.writeString(this.slug);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.amount);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.cryptoCurrency);
            outputSerializedData.writeInt64(this.cryptoAmount);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
