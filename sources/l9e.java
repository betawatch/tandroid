// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class l9e extends TLMethod {
    private int flags;
    public int limit;
    public String offset;
    public boolean order_by_date;
    public boolean order_by_revenue;
    public g8c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        cjd cjdVar;
        if (-1261053863 != i) {
            cjdVar = null;
        } else {
            cjdVar = new cjd();
            cjdVar.suggested_bots = new ArrayList<>();
            cjdVar.users = new ArrayList<>();
        }
        return (cjd) TLObject.TLdeserialize("payments.suggestedStarRefBots", cjdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getSuggestedStarRefBots";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(225134839);
        int flag = TLObject.setFlag(this.flags, 1, this.order_by_revenue);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.order_by_date);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
