// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class czb extends TLObject {
    public long client_id;
    public String first_name;
    public int flags;
    public String last_name;
    public h1d note;
    public String phone;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPhoneContact";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.client_id = inputSerializedData.readInt64(z);
        this.phone = inputSerializedData.readString(z);
        this.first_name = inputSerializedData.readString(z);
        this.last_name = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.note = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1780335806);
        int flag = TLObject.setFlag(this.flags, 1, this.note != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.client_id);
        outputSerializedData.writeString(this.phone);
        outputSerializedData.writeString(this.first_name);
        outputSerializedData.writeString(this.last_name);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.note.serializeToStream(outputSerializedData);
        }
    }
}
