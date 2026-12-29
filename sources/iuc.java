// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class iuc extends TLObject {
    public ArrayList<Long> documents = new ArrayList<>();
    public String emoticon;

    public static iuc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (iuc) TLObject.TLdeserialize("stickerPack", 313694676 != i ? null : new iuc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stickerPack";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
        this.documents = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(313694676);
        outputSerializedData.writeString(this.emoticon);
        Vector.serializeLong(outputSerializedData, this.documents);
    }
}
