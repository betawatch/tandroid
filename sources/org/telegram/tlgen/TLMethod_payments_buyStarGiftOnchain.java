package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_payments_buyStarGiftOnchain extends TLMethod<TL_stars.StarGiftOnchainSalePayload> {
    public long expected_amount;
    private int flags;
    public TLRPC.TL_textWithEntities message;
    public TLRPC.InputPeer peer;
    public boolean show_name;
    public String slug;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1551278953);
        int flag = TLObject.setFlag(this.flags, 4, this.show_name);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.peer != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.message != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeInt64(this.expected_amount);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars.StarGiftOnchainSalePayload deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.StarGiftOnchainSalePayload.TLdeserialize(inputSerializedData, i, z);
    }
}
