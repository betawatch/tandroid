// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f7c extends e7c {
    public ArrayList<e7c> value;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "jsonArray";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.value = Vector.deserialize(inputSerializedData, new ffb((byte) 24), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-146520221);
        Vector.serialize(outputSerializedData, this.value);
    }
}
