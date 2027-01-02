// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class grd extends frd {
    public ArrayList<hxc> collections;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftCollections";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.collections = Vector.deserialize(inputSerializedData, new kmd((byte) 23), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1977011469);
        Vector.serialize(outputSerializedData, this.collections);
    }
}
