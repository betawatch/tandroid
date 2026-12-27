// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kmc extends TLObject {
    public ArrayList<a6c> missing_invitees = new ArrayList<>();
    public TLRPC.Updates updates;

    public static kmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (kmc) TLObject.TLdeserialize("messages.invitedUsers", 2136862630 != i ? null : new kmc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.invitedUsers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = TLRPC.Updates.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.missing_invitees = Vector.deserialize(inputSerializedData, new fjc((byte) 13), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2136862630);
        this.updates.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.missing_invitees);
    }
}
