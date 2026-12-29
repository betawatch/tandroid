// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dzc extends rvc {
    public ukc peer;
    public TLRPC.Reaction reaction;
    public int story_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateNewStoryReaction";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.story_id = inputSerializedData.readInt32(z);
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(405070859);
        outputSerializedData.writeInt32(this.story_id);
        this.peer.serializeToStream(outputSerializedData);
        this.reaction.serializeToStream(outputSerializedData);
    }
}
