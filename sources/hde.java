// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hde extends TLMethod {
    public g8c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        nkd nkdVar;
        if (-890861720 != i) {
            nkdVar = null;
        } else {
            nkdVar = new nkd();
            nkdVar.chats = new ArrayList<>();
            nkdVar.users = new ArrayList<>();
        }
        return (nkd) TLObject.TLdeserialize("stories.peerStories", nkdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.getPeerStories";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(743103056);
        this.peer.serializeToStream(outputSerializedData);
    }
}
