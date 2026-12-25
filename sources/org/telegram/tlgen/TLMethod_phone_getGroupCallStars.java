package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_phone_getGroupCallStars extends TLMethod<TL_phone.groupCallStars> {
    public TLRPC.InputGroupCall call;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1868784386);
        this.call.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_phone.groupCallStars deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.groupCallStars.TLdeserialize(inputSerializedData, i, z);
    }
}
