// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class mde extends TLMethod {
    private int flags;
    public boolean forwards_first;
    public int id;
    public int limit;
    public String offset;
    public g8c peer;
    public TLRPC.Reaction reaction;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        pkd pkdVar;
        if (-1436583780 != i) {
            pkdVar = null;
        } else {
            pkdVar = new pkd();
            pkdVar.reactions = new ArrayList<>();
            pkdVar.chats = new ArrayList<>();
            pkdVar.users = new ArrayList<>();
        }
        return (pkd) TLObject.TLdeserialize("stories.storyReactionsList", pkdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.getStoryReactionsList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1179482081);
        int flag = TLObject.setFlag(this.flags, 4, this.forwards_first);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.reaction != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.offset != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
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
