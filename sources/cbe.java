// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cbe extends TLMethod {
    private int flags;
    public int id;
    public int limit;
    public String offset;
    public r2c peer;
    public zpc reaction;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        snd sndVar;
        if (834488621 != i) {
            sndVar = null;
        } else {
            sndVar = new snd();
            sndVar.reactions = new ArrayList<>();
            sndVar.chats = new ArrayList<>();
            sndVar.users = new ArrayList<>();
        }
        return (snd) TLObject.TLdeserialize("messages.messageReactionsList", sndVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getMessageReactionsList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1176190792);
        int flag = TLObject.setFlag(this.flags, 1, this.reaction != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.offset != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reaction.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.offset);
        }
        outputSerializedData.writeInt32(this.limit);
    }
}
