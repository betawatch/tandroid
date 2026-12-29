// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cid extends TLObject {
    public boolean chat_notifications_enabled;
    public ArrayList<bxb> chats;
    public int count;
    public int flags;
    public ArrayList<voc> gifts;
    public boolean inexact;
    public String next_offset;
    public ArrayList<k2d> users;

    public static cid a(InputSerializedData inputSerializedData, int i, boolean z) {
        cid cidVar;
        if (-1779201615 != i) {
            cidVar = null;
        } else {
            cidVar = new cid();
            cidVar.gifts = new ArrayList<>();
            cidVar.chats = new ArrayList<>();
            cidVar.users = new ArrayList<>();
        }
        return (cid) TLObject.TLdeserialize("payments.savedStarGifts", cidVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.savedStarGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inexact = TLObject.hasFlag(readInt32, 4);
        this.count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.chat_notifications_enabled = inputSerializedData.readBool(z);
        }
        this.gifts = Vector.deserialize(inputSerializedData, new bgd((byte) 13), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1779201615);
        int flag = TLObject.setFlag(this.flags, 4, this.inexact);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.count);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeBool(this.chat_notifications_enabled);
        }
        Vector.serialize(outputSerializedData, this.gifts);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
