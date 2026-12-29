// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h7c extends c7c {
    public int flags;
    public TLRPC.TL_textWithEntities message;
    public int months;
    public sbc user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputInvoicePremiumGiftStars";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.user_id = sbc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.months = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-625298705);
        outputSerializedData.writeInt32(this.flags);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.months);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
