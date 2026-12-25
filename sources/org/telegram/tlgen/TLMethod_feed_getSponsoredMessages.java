package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_feed_getSponsoredMessages extends TLMethod<TLRPC.messages_SponsoredMessages> {
    private int flags;
    public boolean for_you;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2018568492);
        int flag = TLObject.setFlag(this.flags, 1, this.for_you);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.messages_SponsoredMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_SponsoredMessages.TLdeserialize(inputSerializedData, i, z);
    }
}
