// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gid extends TLObject {
    public ArrayList<gzb> imported;
    public ArrayList<lpc> popular_invites;
    public ArrayList<Long> retry_contacts;
    public ArrayList<s8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.importedContacts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.imported = Vector.deserialize(inputSerializedData, new ddd((byte) 27), z);
        this.popular_invites = Vector.deserialize(inputSerializedData, new ddd((byte) 28), z);
        this.retry_contacts = Vector.deserializeLong(inputSerializedData, z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2010127419);
        Vector.serialize(outputSerializedData, this.imported);
        Vector.serialize(outputSerializedData, this.popular_invites);
        Vector.serializeLong(outputSerializedData, this.retry_contacts);
        Vector.serialize(outputSerializedData, this.users);
    }
}
