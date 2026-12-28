// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d8d extends c8d {
    public ArrayList<f8d> categories;
    public ArrayList<Integer> selected;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.interestCategories";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.categories = Vector.deserialize(inputSerializedData, new y6d((byte) 11), z);
        this.selected = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-323604576);
        Vector.serialize(outputSerializedData, this.categories);
        Vector.serializeInt(outputSerializedData, this.selected);
    }
}
