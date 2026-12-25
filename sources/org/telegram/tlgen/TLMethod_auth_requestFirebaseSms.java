package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_auth_requestFirebaseSms extends TLMethod<TLRPC.Bool> {
    private int flags;
    public String ios_push_secret;
    public String phone_code_hash;
    public String phone_number;
    public String play_integrity_token;
    public String safety_net_token;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1908857314);
        int flag = TLObject.setFlag(this.flags, 1, this.safety_net_token != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.play_integrity_token != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.ios_push_secret != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.phone_number);
        outputSerializedData.writeString(this.phone_code_hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.safety_net_token);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.play_integrity_token);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.ios_push_secret);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
