// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fmd extends TLObject {
    public long balance;
    public ArrayList<bxb> chats;
    private int flags;
    public String next_offset;
    public ArrayList<TL_wallet.walletTransaction> transactions;
    public ArrayList<k2d> users;

    public static fmd a(InputSerializedData inputSerializedData, int i, boolean z) {
        fmd fmdVar;
        if (1126356389 != i) {
            fmdVar = null;
        } else {
            fmdVar = new fmd();
            fmdVar.transactions = new ArrayList<>();
            fmdVar.chats = new ArrayList<>();
            fmdVar.users = new ArrayList<>();
        }
        return (fmd) TLObject.TLdeserialize("wallet.transactions", fmdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.transactions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.balance = inputSerializedData.readInt64(z);
        this.transactions = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1126356389);
        int flag = TLObject.setFlag(this.flags, 1, this.next_offset != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.balance);
        Vector.serialize(outputSerializedData, this.transactions);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
