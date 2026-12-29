// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m6c extends h6c {
    public boolean big;
    private int flags;
    public g8c peer;
    public long photo_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPeerPhotoFileLocation";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.big = TLObject.hasFlag(readInt32, 1);
        this.peer = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.photo_id = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(925204121);
        int flag = TLObject.setFlag(this.flags, 1, this.big);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.photo_id);
    }
}
