// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gjc extends ejc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.contacts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.contacts = Vector.deserialize(inputSerializedData, new fjc((byte) 0), z);
        this.saved_count = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-353862078);
        Vector.serialize(outputSerializedData, this.contacts);
        outputSerializedData.writeInt32(this.saved_count);
        Vector.serialize(outputSerializedData, this.users);
    }
}
