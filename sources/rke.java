// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rke extends TLMethod {
    public long allow_paid_stars;
    public c2c call;
    public int flags;
    public TLRPC.TL_textWithEntities message;
    public long random_id;
    public h4c send_as;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return g8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.sendGroupCallMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1311697904);
        int flag = TLObject.setFlag(this.flags, 2, this.send_as != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
        this.message.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.allow_paid_stars);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
    }
}
