// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cpc extends bpc {
    public int count;
    public ArrayList<TLRPC.Document> documents;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "users.savedMusic";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.documents = Vector.deserialize(inputSerializedData, new qid((byte) 24), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(883094167);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
