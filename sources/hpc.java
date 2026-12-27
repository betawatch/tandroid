// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hpc extends TLObject {
    public ArrayList<m3c> channels;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.groupCallStreamChannels";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channels = Vector.deserialize(inputSerializedData, new fjc((byte) 28), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-790330702);
        Vector.serialize(outputSerializedData, this.channels);
    }
}
