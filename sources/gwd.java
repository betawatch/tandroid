// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gwd extends TLMethod {
    public ArrayList<t5c> contacts = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ead eadVar;
        if (2010127419 != i) {
            eadVar = null;
        } else {
            eadVar = new ead();
            eadVar.imported = new ArrayList<>();
            eadVar.popular_invites = new ArrayList<>();
            eadVar.retry_contacts = new ArrayList<>();
            eadVar.users = new ArrayList<>();
        }
        return (ead) TLObject.TLdeserialize("contacts.importedContacts", eadVar, inputSerializedData, i, z);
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
