// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pfc extends mfc {
    public ArrayList<byte[]> options;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messagePeerVoteMultiple";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.options = Vector.deserializeByteArray(inputSerializedData, z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1177089766);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeByteArray(outputSerializedData, this.options);
        outputSerializedData.writeInt32(this.date);
    }
}
