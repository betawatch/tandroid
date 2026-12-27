// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class kfd extends TLMethod {
    private int flags;
    public boolean keep_on_profile;
    public t4c stargift;
    public byte[] tmp_password;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.withdrawStarGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-333434706);
        int flag = TLObject.setFlag(this.flags, 1, this.keep_on_profile);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.stargift.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.tmp_password);
    }
}
