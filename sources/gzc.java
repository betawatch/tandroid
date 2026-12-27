// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gzc extends TLMethod {
    public TLRPC.InputChannel community;
    public TLRPC.InputPeer participant;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qhc qhcVar;
        if (-1921494742 != i) {
            qhcVar = null;
        } else {
            qhcVar = new qhc();
            qhcVar.creator_chat_ids = new ArrayList<>();
            qhcVar.joined_chat_ids = new ArrayList<>();
            qhcVar.chats = new ArrayList<>();
            qhcVar.users = new ArrayList<>();
        }
        return (qhc) TLObject.TLdeserialize("communities.participantJoinedChats", qhcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "communities.getParticipantJoinedChats";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-125916245);
        this.community.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
    }
}
