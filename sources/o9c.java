// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o9c extends TLObject {
    public ArrayList<Long> documents = new ArrayList<>();
    public String emoticon;

    public static o9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (o9c) TLObject.TLdeserialize("stickerPack", 313694676 != i ? null : new o9c(), inputSerializedData, i, z);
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
