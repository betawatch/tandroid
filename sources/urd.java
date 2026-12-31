// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class urd extends trd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starsStatus";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.balance = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.subscriptions = Vector.deserialize(inputSerializedData, new ppd((byte) 15), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.subscriptions_next_offset = inputSerializedData.readString(z);
        }
        byte b = 16;
        if (TLObject.hasFlag(this.flags, 16)) {
            this.subscriptions_missing_balance = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.history = Vector.deserialize(inputSerializedData, new ppd(b), z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1822222573);
        outputSerializedData.writeInt32(this.flags);
        this.balance.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.subscriptions);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.subscriptions_next_offset);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.subscriptions_missing_balance);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.history);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
