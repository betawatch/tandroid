// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ajd extends zid {
    public ArrayList<cjd> categories;
    public ArrayList<Integer> selected;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.interestCategories";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.categories = Vector.deserialize(inputSerializedData, new mid((byte) 3), z);
        this.selected = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-323604576);
        Vector.serialize(outputSerializedData, this.categories);
        Vector.serializeInt(outputSerializedData, this.selected);
    }
}
