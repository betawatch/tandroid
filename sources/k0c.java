// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k0c extends h0c {
    public ArrayList<TLRPC.Message> messages;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feedItemMessageGroup";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.messages = Vector.deserialize(inputSerializedData, new wbe((byte) 23), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1697598577);
        Vector.serialize(outputSerializedData, this.messages);
    }
}
