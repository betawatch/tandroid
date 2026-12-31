// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cod extends bod {
    public ArrayList<iqb> chats;
    public ArrayList<fac> messages;
    public ArrayList<pqc> quick_replies;
    public ArrayList<s8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.quickReplies";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.quick_replies = Vector.deserialize(inputSerializedData, new zgc((byte) 25), z);
        this.messages = Vector.deserialize(inputSerializedData, new nkb((byte) 11), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-963811691);
        Vector.serialize(outputSerializedData, this.quick_replies);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
