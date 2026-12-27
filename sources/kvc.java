// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kvc extends TLMethod {
    private int flags;
    public String ios_push_secret;
    public String phone_code_hash;
    public String phone_number;
    public String play_integrity_token;
    public String safety_net_token;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.requestFirebaseSms";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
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
}
