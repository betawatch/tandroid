// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rsd extends TLMethod {
    public h2c community;
    public p5c participant;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        a7d a7dVar;
        if (-1921494742 != i) {
            a7dVar = null;
        } else {
            a7dVar = new a7d();
            a7dVar.creator_chat_ids = new ArrayList<>();
            a7dVar.joined_chat_ids = new ArrayList<>();
            a7dVar.chats = new ArrayList<>();
            a7dVar.users = new ArrayList<>();
        }
        return (a7d) TLObject.TLdeserialize("communities.participantJoinedChats", a7dVar, inputSerializedData, i, z);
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
