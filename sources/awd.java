// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class awd extends TLMethod {
    private int flags;
    public String phone_code;
    public String phone_code_hash;
    public t4c sim;
    public v4c status;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return k8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.confirmSimBind";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1515530308);
        int flag = TLObject.setFlag(this.flags, 1, this.sim != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.status != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.phone_code_hash);
        outputSerializedData.writeString(this.phone_code);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.sim.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.status.serializeToStream(outputSerializedData);
        }
    }
}
