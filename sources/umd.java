// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class umd extends tmd {
    public ArrayList<mtb> groups;
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.emojiGroups";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.groups = Vector.deserialize(inputSerializedData, new kmd((byte) 1), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2011186869);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.groups);
    }
}
