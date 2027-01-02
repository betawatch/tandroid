// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kbc extends hbc {
    public final /* synthetic */ byte a;

    public /* synthetic */ kbc(byte b) {
        this.a = b;
    }

    @Override // hbc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.currency = inputSerializedData.readString(z);
                this.total_amount = inputSerializedData.readInt64(z);
                break;
            default:
                int readInt32 = inputSerializedData.readInt32(z) & (-17);
                this.flags = readInt32;
                this.recurring_init = TLObject.hasFlag(readInt32, 4);
                this.recurring_used = TLObject.hasFlag(this.flags, 8);
                this.currency = inputSerializedData.readString(z);
                this.total_amount = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.invoice_slug = inputSerializedData.readString(z);
                    break;
                }
                break;
        }
    }
}
