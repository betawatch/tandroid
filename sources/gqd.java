// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gqd extends TLObject {
    public yfb boost;
    public int date;
    public int days;
    public int flags;
    public ylc from_id;
    public int giveaway_msg_id;
    public int months;
    public int used_date;
    public boolean via_giveaway;
    public long to_id = -1;
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.checkedGiftCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_giveaway = TLObject.hasFlag(readInt32, 4);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        byte b = 8;
        if (TLObject.hasFlag(this.flags, 8)) {
            this.giveaway_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.to_id = inputSerializedData.readInt64(z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.days = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.used_date = inputSerializedData.readInt32(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new j0d(b), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
        this.months = Math.round(this.days / 30.0f);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-342343793);
        int flag = TLObject.setFlag(this.flags, 4, this.via_giveaway);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.from_id != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.giveaway_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.to_id);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.days);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.used_date);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
