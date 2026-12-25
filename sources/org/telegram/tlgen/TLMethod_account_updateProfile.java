package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_account_updateProfile extends TLMethod<TLRPC.User> {
    public String about;
    public String first_name;
    private int flags;
    public String last_name;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2018596725);
        int flag = TLObject.setFlag(this.flags, 1, this.first_name != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.last_name != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.about != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.first_name);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.last_name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.about);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.User deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
    }
}
