// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ngd extends TLObject {
    public int count;
    public ArrayList<fpc> positions;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.searchResultsPositions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.positions = Vector.deserialize(inputSerializedData, new bgd((byte) 3), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1404185519);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.positions);
    }
}
