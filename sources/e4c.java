// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class e4c extends v3c {
    public r2c peer;
    public int story_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputReplyToStory";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = r2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1484862010);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.story_id);
    }
}
