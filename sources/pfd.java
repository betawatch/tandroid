// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pfd extends ofd {
    public ArrayList<iqc> collections;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftCollections";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.collections = Vector.deserialize(inputSerializedData, new ncd((byte) 17), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1977011469);
        Vector.serialize(outputSerializedData, this.collections);
    }
}
