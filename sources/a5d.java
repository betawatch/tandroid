// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class a5d extends z4d {
    public static final int constructor = 475467473;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "webDocument";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.size = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.attributes = Vector.deserialize(inputSerializedData, new nfe((byte) 7), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt32(this.size);
        outputSerializedData.writeString(this.mime_type);
        Vector.serialize(outputSerializedData, this.attributes);
    }
}
