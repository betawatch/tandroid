// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gnc extends fnc {
    public ArrayList<TL_stars.TL_starGiftCollection> collections;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftCollections";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.collections = Vector.deserialize(inputSerializedData, new xhc((byte) 24), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1977011469);
        Vector.serialize(outputSerializedData, this.collections);
    }
}
