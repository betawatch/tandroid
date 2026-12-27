// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class phc extends ohc {
    public long hash;
    public ArrayList<TLRPC.Document> ringtones;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.savedRingtones";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.ringtones = Vector.deserialize(inputSerializedData, new akd((byte) 24), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1041683259);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.ringtones);
    }
}
