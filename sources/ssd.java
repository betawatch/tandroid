// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ssd extends qsd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "photos.photosSlice";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.photos = Vector.deserialize(inputSerializedData, new tbc((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(352657236);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.photos);
        Vector.serialize(outputSerializedData, this.users);
    }
}
