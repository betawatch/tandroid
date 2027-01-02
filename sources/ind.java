// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ind extends hnd {
    public long hash;
    public ArrayList<vzc> sets;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.foundStickerSets";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.sets = Vector.deserialize(inputSerializedData, new lhd((byte) 22), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1963942446);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.sets);
    }
}
