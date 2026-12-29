// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oad extends nad {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "ephemeral.welcomeMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.messages = Vector.deserialize(inputSerializedData, new r67((byte) 29), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(273664114);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.messages);
    }
}
