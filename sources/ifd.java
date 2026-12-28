// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ifd extends TLObject {
    public boolean chat_notifications_enabled;
    public ArrayList<tub> chats;
    public int count;
    public int flags;
    public ArrayList<dmc> gifts;
    public String next_offset;
    public ArrayList<qzc> users;

    public static ifd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ifd ifdVar;
        if (-1779201615 != i) {
            ifdVar = null;
        } else {
            ifdVar = new ifd();
            ifdVar.gifts = new ArrayList<>();
            ifdVar.chats = new ArrayList<>();
            ifdVar.users = new ArrayList<>();
        }
        return (ifd) TLObject.TLdeserialize("payments.savedStarGifts", ifdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.savedStarGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.chat_notifications_enabled = inputSerializedData.readBool(z);
        }
        this.gifts = Vector.deserialize(inputSerializedData, new ncd((byte) 14), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1779201615);
        outputSerializedData.writeInt32(this.flags);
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
