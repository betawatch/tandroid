package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class TLMethod_wallet_setCardStickers extends TLMethod<TL_wallet.card> {
    public String bg_nft_address;
    private int flags;
    public ArrayList<TL_wallet.inputWalletCardSticker> stickers = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(109382060);
        int flag = TLObject.setFlag(this.flags, 1, this.bg_nft_address != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.stickers);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.bg_nft_address);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.card deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.card.TLdeserialize(inputSerializedData, i, z);
    }
}
