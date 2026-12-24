package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_auth_firebasePnvSignUp extends TLMethod<TLRPC.auth_Authorization> {
    public String first_name;
    private int flags;
    public String last_name;
    public boolean no_joined_notifications;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2017422166);
        int flag = TLObject.setFlag(this.flags, 1, this.no_joined_notifications);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.first_name);
        outputSerializedData.writeString(this.last_name);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.auth_Authorization deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_Authorization.TLdeserialize(inputSerializedData, i, z);
    }
}
