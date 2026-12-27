// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ejc extends djc {
    public ArrayList<TLRPC.TL_help_peerColorOption> colors;
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.peerColors";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.colors = Vector.deserialize(inputSerializedData, new xhc((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(16313608);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.colors);
    }
}
