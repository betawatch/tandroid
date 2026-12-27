// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ucc extends x9c {
    public ArrayList<byte[]> options;
    public TLRPC.Peer peer;
    public long poll_id;
    public ArrayList<Integer> positions;
    public int qts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateMessagePollVote";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.poll_id = inputSerializedData.readInt64(z);
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.options = Vector.deserializeByteArray(inputSerializedData, z);
        this.positions = Vector.deserializeInt(inputSerializedData, z);
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1989799956);
        outputSerializedData.writeInt64(this.poll_id);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeByteArray(outputSerializedData, this.options);
        Vector.serializeInt(outputSerializedData, this.positions);
        outputSerializedData.writeInt32(this.qts);
    }
}
