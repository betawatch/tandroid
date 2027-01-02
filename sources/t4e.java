// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t4e extends TLMethod {
    public hyb community;
    public r2c participant;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        aid aidVar;
        if (-1921494742 != i) {
            aidVar = null;
        } else {
            aidVar = new aid();
            aidVar.creator_chat_ids = new ArrayList<>();
            aidVar.joined_chat_ids = new ArrayList<>();
            aidVar.chats = new ArrayList<>();
            aidVar.users = new ArrayList<>();
        }
        return (aid) TLObject.TLdeserialize("communities.participantJoinedChats", aidVar, inputSerializedData, i, z);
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
