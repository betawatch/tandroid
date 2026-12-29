// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mvd extends TLMethod {
    public y4c community;
    public g8c participant;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        t9d t9dVar;
        if (-1921494742 != i) {
            t9dVar = null;
        } else {
            t9dVar = new t9d();
            t9dVar.creator_chat_ids = new ArrayList<>();
            t9dVar.joined_chat_ids = new ArrayList<>();
            t9dVar.chats = new ArrayList<>();
            t9dVar.users = new ArrayList<>();
        }
        return (t9d) TLObject.TLdeserialize("communities.participantJoinedChats", t9dVar, inputSerializedData, i, z);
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
