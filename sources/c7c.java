// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class c7c extends t6c {
    public static final int constructor = 1484862010;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "inputReplyToStory";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.story_id);
    }
}
