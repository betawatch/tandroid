// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class moe extends TLMethod {
    public byte[] body;
    private int flags;
    public int msg_id;
    public long session_id;
    public String trace_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new ctd((byte) 14));
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.tonConnectSubmitResponse";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-87655108);
        int flag = TLObject.setFlag(this.flags, 1, this.trace_id != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeByteArray(this.body);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.trace_id);
        }
    }
}
