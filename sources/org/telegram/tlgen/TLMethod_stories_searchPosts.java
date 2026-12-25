package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class TLMethod_stories_searchPosts extends TLMethod<TL_stories.TL_foundStories> {
    public TL_stories.MediaArea area;
    private int flags;
    public String hashtag;
    public int limit;
    public String offset;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-780072697);
        int flag = TLObject.setFlag(this.flags, 1, this.hashtag != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.area != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.peer != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.hashtag);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.area.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stories.TL_foundStories deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_foundStories.TLdeserialize(inputSerializedData, i, z);
    }
}
