package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class TLMethod_stories_getStoryReactionsList extends TLMethod<TL_stories.TL_storyReactionsList> {
    private int flags;
    public boolean forwards_first;
    public int id;
    public int limit;
    public String offset;
    public TLRPC.InputPeer peer;
    public TLRPC.Reaction reaction;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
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

    @Override // org.telegram.tgnet.TLMethod
    public TL_stories.TL_storyReactionsList deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_storyReactionsList.TLdeserialize(inputSerializedData, i, z);
    }
}
