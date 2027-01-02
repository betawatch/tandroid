// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kid extends TLObject {
    public ArrayList<ywb> imported;
    public ArrayList<uoc> popular_invites;
    public ArrayList<Long> retry_contacts;
    public ArrayList<w8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.importedContacts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.imported = Vector.deserialize(inputSerializedData, new lhd((byte) 8), z);
        this.popular_invites = Vector.deserialize(inputSerializedData, new lhd((byte) 9), z);
        this.retry_contacts = Vector.deserializeLong(inputSerializedData, z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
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
