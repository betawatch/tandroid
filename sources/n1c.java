// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n1c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long amount;
    public int date;
    public int pos;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auctionBidLevel";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pos = inputSerializedData.readInt32(z);
        this.amount = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(822231244);
        outputSerializedData.writeInt32(this.pos);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt32(this.date);
    }
}
