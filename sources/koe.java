// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class koe extends TLMethod {
    public String bg_nft_address;
    private int flags;
    public ArrayList<r6c> stickers;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return tud.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.setCardStickers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(109382060);
        int flag = TLObject.setFlag(this.flags, 1, this.bg_nft_address != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.stickers);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.bg_nft_address);
        }
    }
}
