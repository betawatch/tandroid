// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u0c extends n0c {
    public int flags;
    public long gift_id;
    public boolean hide_name;
    public boolean include_upgrade;
    public h1d message;
    public r2c peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputInvoiceStarGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.hide_name = TLObject.hasFlag(readInt32, 1);
        this.include_upgrade = TLObject.hasFlag(this.flags, 4);
        this.peer = r2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.gift_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-396206446);
        int flag = TLObject.setFlag(this.flags, 1, this.hide_name);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.include_upgrade);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.message != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.gift_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
