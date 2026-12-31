// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tme extends TLMethod {
    public r9c area;
    private int flags;
    public String hashtag;
    public int limit;
    public String offset;
    public h4c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        gtd gtdVar;
        if (-488736969 != i) {
            gtdVar = null;
        } else {
            gtdVar = new gtd();
            gtdVar.stories = new ArrayList<>();
            gtdVar.chats = new ArrayList<>();
            gtdVar.users = new ArrayList<>();
        }
        return (gtd) TLObject.TLdeserialize("stories.foundStories", gtdVar, inputSerializedData, i, z);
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
