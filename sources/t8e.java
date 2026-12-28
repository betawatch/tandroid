// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t8e extends TLMethod {
    public long allow_paid_stars;
    public h4c call;
    public int flags;
    public TLRPC.TL_textWithEntities message;
    public long random_id;
    public p5c send_as;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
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
