// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uld extends sld {
    public long bot_id;
    public long query_id;
    public ArrayList<s8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.chatInviteJoinResultWebView";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.query_id = inputSerializedData.readInt64(z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1640638931);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt64(this.query_id);
        Vector.serialize(outputSerializedData, this.users);
    }
}
