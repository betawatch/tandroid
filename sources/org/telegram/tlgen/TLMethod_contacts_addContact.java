package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_contacts_addContact extends TLMethod<TLRPC.Updates> {
    public boolean add_phone_privacy_exception;
    public String first_name;
    private int flags;
    public TLRPC.InputUser id;
    public String last_name;
    public TLRPC.TL_textWithEntities note;
    public String phone;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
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

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
