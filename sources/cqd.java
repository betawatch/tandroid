// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cqd extends TLObject {
    public ArrayList<iub> connected_bots;
    public int count;
    public ArrayList<s8d> users;

    public static cqd a(InputSerializedData inputSerializedData, int i, boolean z) {
        cqd cqdVar;
        if (-1730811363 != i) {
            cqdVar = null;
        } else {
            cqdVar = new cqd();
            cqdVar.connected_bots = new ArrayList<>();
            cqdVar.users = new ArrayList<>();
        }
        return (cqd) TLObject.TLdeserialize("payments.connectedStarRefBots", cqdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.connectedStarRefBots";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.connected_bots = Vector.deserialize(inputSerializedData, new ppd((byte) 3), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1730811363);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.connected_bots);
        Vector.serialize(outputSerializedData, this.users);
    }
}
