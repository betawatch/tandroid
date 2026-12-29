// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f1d extends rvc {
    public ArrayList<whc> extended_media;
    public ukc peer;
    public int story_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateStoryExtendedMedia";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_id = inputSerializedData.readInt32(z);
        this.extended_media = Vector.deserialize(inputSerializedData, new nfe((byte) 17), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1237315438);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.story_id);
        Vector.serialize(outputSerializedData, this.extended_media);
    }
}
