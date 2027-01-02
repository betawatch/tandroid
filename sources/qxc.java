// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qxc extends kxc {
    @Override // kxc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-8388481);
        this.flags = readInt32;
        this.require_premium = TLObject.hasFlag(readInt32, 64);
        this.id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.slug = inputSerializedData.readString(z);
        this.num = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.owner_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.owner_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.owner_address = inputSerializedData.readString(z);
        }
        this.attributes = Vector.deserialize(inputSerializedData, new tbc((byte) 23), z);
        this.availability_issued = inputSerializedData.readInt32(z);
        this.availability_total = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gift_address = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            long readInt64 = inputSerializedData.readInt64(z);
            ArrayList<ayc> arrayList = new ArrayList<>(1);
            arrayList.add(xci.b(readInt64));
            this.resell_amount = arrayList;
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.released_by = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
