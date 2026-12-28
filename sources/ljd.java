// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ljd extends TLObject {
    public long balance;
    public ArrayList<tub> chats;
    private int flags;
    public String next_offset;
    public ArrayList<TL_wallet.walletTransaction> transactions;
    public ArrayList<qzc> users;

    public static ljd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ljd ljdVar;
        if (1126356389 != i) {
            ljdVar = null;
        } else {
            ljdVar = new ljd();
            ljdVar.transactions = new ArrayList<>();
            ljdVar.chats = new ArrayList<>();
            ljdVar.users = new ArrayList<>();
        }
        return (ljd) TLObject.TLdeserialize("wallet.transactions", ljdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.transactions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.balance = inputSerializedData.readInt64(z);
        this.transactions = Vector.deserialize(inputSerializedData, new dhd((byte) 12), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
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
