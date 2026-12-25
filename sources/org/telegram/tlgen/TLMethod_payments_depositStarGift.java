package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class TLMethod_payments_depositStarGift extends TLMethod<TL_stars.starGiftDepositPayload> {
    private int flags;
    public boolean hide_sender;
    public TLRPC.InputPeer peer;
    public String slug;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1063064929);
        int flag = TLObject.setFlag(this.flags, 1, this.hide_sender);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.slug);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars.starGiftDepositPayload deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.starGiftDepositPayload.TLdeserialize(inputSerializedData, i, z);
    }
}
