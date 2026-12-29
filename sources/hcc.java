// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hcc extends TLObject {
    public ArrayList<u0c> attributes;
    public String mime_type;
    public int size;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputWebDocument";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.size = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.attributes = Vector.deserialize(inputSerializedData, new nfe((byte) 7), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1678949555);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt32(this.size);
        outputSerializedData.writeString(this.mime_type);
        Vector.serialize(outputSerializedData, this.attributes);
    }
}
