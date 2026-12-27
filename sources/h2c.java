// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h2c extends e2c {
    public ArrayList<TLRPC.Reaction> reactions = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatReactionsSome";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.reactions = Vector.deserialize(inputSerializedData, new cld((byte) 4), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1713193015);
        Vector.serialize(outputSerializedData, this.reactions);
    }
}
