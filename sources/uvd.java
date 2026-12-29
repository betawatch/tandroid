// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uvd extends TLMethod {
    public boolean add_phone_privacy_exception;
    public String first_name;
    private int flags;
    public sbc id;
    public String last_name;
    public TLRPC.TL_textWithEntities note;
    public String phone;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y1d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.addContact";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-642109868);
        int flag = TLObject.setFlag(this.flags, 1, this.add_phone_privacy_exception);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.note != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.first_name);
        outputSerializedData.writeString(this.last_name);
        outputSerializedData.writeString(this.phone);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.note.serializeToStream(outputSerializedData);
        }
    }
}
