package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_wallet_tonConnectRegisterKey extends TLMethod<TL_wallet.tonConnectChallenge> {
    public String client_id;
    public long session_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(864800540);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeString(this.client_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.tonConnectChallenge deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.tonConnectChallenge.TLdeserialize(inputSerializedData, i, z);
    }
}
