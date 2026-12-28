// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o3d extends TLObject {
    public ArrayList<uhc> passkeys;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.passkeys";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.passkeys = Vector.deserialize(inputSerializedData, new vsc((byte) 16), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-119494116);
        Vector.serialize(outputSerializedData, this.passkeys);
    }
}
