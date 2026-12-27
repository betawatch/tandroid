// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class tid extends TLMethod {
    private int flags;
    public boolean forwards_first;
    public int id;
    public boolean just_contacts;
    public int limit;
    public String offset;
    public TLRPC.InputPeer peer;
    public String q;
    public boolean reactions_first;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.StoryViewsList.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.getStoryViewsList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2127707223);
        int flag = TLObject.setFlag(this.flags, 1, this.just_contacts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.reactions_first);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.forwards_first);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.q != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.q);
        }
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
