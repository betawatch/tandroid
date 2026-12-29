// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dmd extends TLObject {
    public ArrayList<kvc> requests;
    public lvc session;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.tonConnectPending";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.session = lvc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.requests = Vector.deserialize(inputSerializedData, new akd((byte) 9), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2050952924);
        this.session.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.requests);
    }
}
