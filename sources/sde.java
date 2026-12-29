// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sde extends TLMethod {
    public mdc area;
    private int flags;
    public String hashtag;
    public int limit;
    public String offset;
    public g8c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        mkd mkdVar;
        if (-488736969 != i) {
            mkdVar = null;
        } else {
            mkdVar = new mkd();
            mkdVar.stories = new ArrayList<>();
            mkdVar.chats = new ArrayList<>();
            mkdVar.users = new ArrayList<>();
        }
        return (mkd) TLObject.TLdeserialize("stories.foundStories", mkdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.searchPosts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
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
}
