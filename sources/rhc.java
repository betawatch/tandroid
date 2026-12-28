// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rhc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public ArrayList<qhc> cells = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageTableRow";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.cells = Vector.deserialize(inputSerializedData, new dpb((byte) 21), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-524237339);
        Vector.serialize(outputSerializedData, this.cells);
    }
}
