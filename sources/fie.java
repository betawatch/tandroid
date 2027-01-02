// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fie extends TLMethod {
    public x4c auction;
    public int version;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        erd erdVar;
        if (1798960364 != i) {
            erdVar = null;
        } else {
            erdVar = new erd();
            erdVar.users = new ArrayList<>();
            erdVar.chats = new ArrayList<>();
        }
        return (erd) TLObject.TLdeserialize("payments.starGiftAuctionState", erdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getStarGiftAuctionState";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1553986774);
        this.auction.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.version);
    }
}
