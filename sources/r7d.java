// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r7d extends e2d {
    public ArrayList<zdc> extended_media;
    public ylc peer;
    public int story_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateStoryExtendedMedia";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_id = inputSerializedData.readInt32(z);
        this.extended_media = Vector.deserialize(inputSerializedData, new tbc((byte) 2), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1237315438);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.story_id);
        Vector.serialize(outputSerializedData, this.extended_media);
    }
}
