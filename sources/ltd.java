// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ltd extends TLMethod {
    public ArrayList<c3c> contacts = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        k7d k7dVar;
        if (2010127419 != i) {
            k7dVar = null;
        } else {
            k7dVar = new k7d();
            k7dVar.imported = new ArrayList<>();
            k7dVar.popular_invites = new ArrayList<>();
            k7dVar.retry_contacts = new ArrayList<>();
            k7dVar.users = new ArrayList<>();
        }
        return (k7d) TLObject.TLdeserialize("contacts.importedContacts", k7dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.importContacts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(746589157);
        Vector.serialize(outputSerializedData, this.contacts);
    }
}
