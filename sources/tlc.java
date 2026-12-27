// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tlc extends rlc {
    public TLRPC.TL_chatInviteExported invite;
    public TLRPC.TL_chatInviteExported new_invite;
    public ArrayList<TLRPC.User> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.exportedChatInviteReplaced";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_invite = TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(572915951);
        this.invite.serializeToStream(outputSerializedData);
        this.new_invite.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
