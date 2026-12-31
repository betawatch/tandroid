// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lnd extends TLObject {
    public ArrayList<cjc> missing_invitees = new ArrayList<>();
    public g8d updates;

    public static lnd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (lnd) TLObject.TLdeserialize("messages.invitedUsers", 2136862630 != i ? null : new lnd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.invitedUsers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = g8d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.missing_invitees = Vector.deserialize(inputSerializedData, new mid((byte) 22), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2136862630);
        this.updates.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.missing_invitees);
    }
}
