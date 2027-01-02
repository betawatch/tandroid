// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kjd extends TLObject {
    public long amount;
    public ylc assigned_to;
    public ovc backdrop;
    public boolean bot_allowed;
    public ArrayList<jlb> chats;
    public long crypto_amount;
    public String crypto_currency;
    public String currency;
    private int flags;
    public boolean is_assigned_to_my_wallet;
    public String owner_address;
    public int purchase_date;
    public String url;
    public ArrayList<w8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "fragment.collectibleInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.bot_allowed = TLObject.hasFlag(readInt32, 1);
        this.is_assigned_to_my_wallet = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.backdrop = (ovc) TLObject.TLdeserialize("shareThemeBackdropOption", 1170331218 != readInt322 ? null : new ovc(), inputSerializedData, readInt322, z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.assigned_to = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        byte b = 8;
        if (TLObject.hasFlag(this.flags, 8)) {
            this.owner_address = inputSerializedData.readString(z);
        }
        this.purchase_date = inputSerializedData.readInt32(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        this.crypto_currency = inputSerializedData.readString(z);
        this.crypto_amount = inputSerializedData.readInt64(z);
        this.url = inputSerializedData.readString(z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d(b), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1651093407);
        int flag = TLObject.setFlag(this.flags, 1, this.bot_allowed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.is_assigned_to_my_wallet);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.backdrop != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.assigned_to != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.owner_address != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.backdrop.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.assigned_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.owner_address);
        }
        outputSerializedData.writeInt32(this.purchase_date);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeString(this.crypto_currency);
        outputSerializedData.writeInt64(this.crypto_amount);
        outputSerializedData.writeString(this.url);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
