// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c6e extends TLMethod {
    public long gift_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        yfd yfdVar;
        if (1038213101 != i) {
            yfdVar = null;
        } else {
            yfdVar = new yfd();
            yfdVar.sample_attributes = new ArrayList<>();
            yfdVar.prices = new ArrayList<>();
            yfdVar.next_prices = new ArrayList<>();
        }
        return (yfd) TLObject.TLdeserialize("payments.starGiftUpgradePreview", yfdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getStarGiftUpgradePreview";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1667580751);
        outputSerializedData.writeInt64(this.gift_id);
    }
}
