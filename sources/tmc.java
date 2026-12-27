// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tmc extends TLObject {
    public ArrayList<c1c> connected_bots;
    public int count;
    public ArrayList<TLRPC.User> users;

    public static tmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        tmc tmcVar;
        if (-1730811363 != i) {
            tmcVar = null;
        } else {
            tmcVar = new tmc();
            tmcVar.connected_bots = new ArrayList<>();
            tmcVar.users = new ArrayList<>();
        }
        return (tmc) TLObject.TLdeserialize("payments.connectedStarRefBots", tmcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.connectedStarRefBots";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.connected_bots = Vector.deserialize(inputSerializedData, new xhc((byte) 20), z);
        this.users = Vector.deserialize(inputSerializedData, new qid((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1730811363);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.connected_bots);
        Vector.serialize(outputSerializedData, this.users);
    }
}
