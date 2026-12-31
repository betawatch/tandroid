// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ctb extends zsb {
    public ArrayList<qqc> reactions = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatReactionsSome";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.reactions = Vector.deserialize(inputSerializedData, new nkb((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1713193015);
        Vector.serialize(outputSerializedData, this.reactions);
    }
}
