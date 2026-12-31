// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pmd extends omd {
    public ArrayList<gwb> groups;
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.emojiGroups";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.groups = Vector.deserialize(inputSerializedData, new mid((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2011186869);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.groups);
    }
}
