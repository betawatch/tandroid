// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ndc extends kdc {
    public final /* synthetic */ byte a;

    public /* synthetic */ ndc(byte b) {
        this.a = b;
    }

    @Override // kdc, org.telegram.tgnet.TLObject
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
