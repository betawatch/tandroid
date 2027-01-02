// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ncd extends hcd {
    private int flags;
    public boolean own_profile;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletTransactionPeerTelegramGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.own_profile = TLObject.hasFlag(readInt32, 1);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-193817447);
        int flag = TLObject.setFlag(this.flags, 1, this.own_profile);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
