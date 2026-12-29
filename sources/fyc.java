// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fyc extends rvc {
    public y6c call;
    public ArrayList<u3c> participants;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallParticipants";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = y6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.participants = Vector.deserialize(inputSerializedData, new wxc((byte) 1), z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-219423922);
        this.call.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.participants);
        outputSerializedData.writeInt32(this.version);
    }
}
