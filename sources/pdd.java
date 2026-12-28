// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pdd extends odd {
    public ArrayList<cmc> tags = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.savedReactionTags";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.tags = Vector.deserialize(inputSerializedData, new ncd((byte) 2), z);
        this.hash = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(844731658);
        Vector.serialize(outputSerializedData, this.tags);
        outputSerializedData.writeInt64(this.hash);
    }
}
