// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fgc extends cgc {
    public final /* synthetic */ byte a;

    public /* synthetic */ fgc(byte b) {
        this.a = b;
    }

    @Override // cgc, org.telegram.tgnet.TLObject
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
