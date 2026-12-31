// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gld extends fld {
    public int hash;
    public ArrayList<blb> reactions;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.availableReactions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.reactions = Vector.deserialize(inputSerializedData, new mid((byte) 13), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1989032621);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.reactions);
    }
}
