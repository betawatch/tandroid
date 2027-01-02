// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hid extends gid {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.contacts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.contacts = Vector.deserialize(inputSerializedData, new lhd((byte) 7), z);
        this.saved_count = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-353862078);
        Vector.serialize(outputSerializedData, this.contacts);
        outputSerializedData.writeInt32(this.saved_count);
        Vector.serialize(outputSerializedData, this.users);
    }
}
