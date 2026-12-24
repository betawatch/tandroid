package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_phone_getGroupCall extends TLMethod<TL_phone.groupCall> {
    public TLRPC.InputGroupCall call;
    public int limit;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(68699611);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_phone.groupCall deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.groupCall.TLdeserialize(inputSerializedData, i, z);
    }
}
