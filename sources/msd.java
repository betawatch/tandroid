// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class msd extends ksd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "photos.photosSlice";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(352657236);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.photos);
        Vector.serialize(outputSerializedData, this.users);
    }
}
