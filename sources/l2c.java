// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l2c extends g2c {
    public int flags;
    public TLRPC.TL_textWithEntities message;
    public int months;
    public w7c user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputInvoicePremiumGiftStars";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.user_id = w7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
