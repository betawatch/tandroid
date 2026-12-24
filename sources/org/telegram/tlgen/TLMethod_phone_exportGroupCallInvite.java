package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_phone_exportGroupCallInvite extends TLMethod<TL_phone.exportedGroupCallInvite> {
    public TLRPC.InputGroupCall call;
    public boolean can_self_unmute;
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-425040769);
        int flag = TLObject.setFlag(this.flags, 1, this.can_self_unmute);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.call.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_phone.exportedGroupCallInvite deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.exportedGroupCallInvite.TLdeserialize(inputSerializedData, i, z);
    }
}
