// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tvd extends TLMethod {
    public boolean call_requests_disabled;
    public boolean confirmed;
    public boolean encrypted_requests_disabled;
    public int flags;
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new isd((byte) 25));
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.changeAuthorizationSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1089766498);
        int flag = TLObject.setFlag(this.flags, 8, this.confirmed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.encrypted_requests_disabled);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeBool(this.call_requests_disabled);
        }
    }
}
