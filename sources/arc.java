// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class arc extends TLObject {
    public ArrayList<TL_wallet.tonConnectRequest> requests;
    public TL_wallet.tonConnectSession session;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.tonConnectPending";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.session = TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.requests = Vector.deserialize(inputSerializedData, new npc((byte) 11), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2050952924);
        this.session.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.requests);
    }
}
