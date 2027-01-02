// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b5d extends e2d {
    public ArrayList<byte[]> options;
    public ylc peer;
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
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
