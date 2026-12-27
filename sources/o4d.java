// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o4d extends TLMethod {
    public static final /* synthetic */ int a = 0;
    public ArrayList<Integer> id = new ArrayList<>();
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.deleteScheduledMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.InputPeer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1504586518);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
    }
}
